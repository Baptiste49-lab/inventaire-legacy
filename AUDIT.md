# Audit du dépôt `inventaire-legacy`

Audit fait le 16/12/2026, sans rien modifier dans le dépôt : `git log --all --graph`, `git log --all --format='%h %an <%ae> %s'`,
`git show --stat <commit>`, lecture des sources.

## Défauts constatés

| # | Défaut | Où | Pourquoi c'est un problème | Ce qu'on fait |
|---|--------|----|----------------------------|---------------|
| 1 | **Secret commité** : `PAIEMENT_API_KEY` en clair | `.env`, ajouté par le commit « fix » (supprimé par la purge, voir ci-dessous) | Toute personne qui clone le dépôt récupère la clé, même si on supprime le fichier plus tard : elle reste dans l'historique | Retirer `.env` de **tout** l'historique avec `git filter-repo` avant de publier, ignorer `.env`, versionner un `.env.example` sans valeur |
| 2 | **Binaire de build versionné** | `target/Panier.class`, commit `ba69647` (« fix 2 ») | Un fichier généré se recompile, grossit le dépôt et provoque des conflits inutiles | `git rm -r target`, ignorer `target/` et `*.class` |
| 3 | **Fichier de sauvegarde versionné** | `src/Panier.java.bak`, commit `ba69647` | Copie morte du code, source de confusion (laquelle est la bonne ?) ; Git sert justement à garder l'ancienne version | `git rm`, ignorer `*.bak` |
| 4 | **Messages de commit illisibles** | `modifs`, `fix`, `fix 2`, `final`, `final VRAI`, `wip`, `taux`, `ça marche ???` | Impossible de savoir ce qui a changé et pourquoi sans lire chaque diff ; `git log` ne sert plus à rien | Format imposé dans `CONTRIBUTING.md` (Conventional Commits) ; on ne réécrit pas les anciens messages |
| 5 | **Même développeur sous deux identités** | `Marc Durand <marc.durand@perso.example>` et `m.durand <m.durand@ecole.example>` | Les statistiques (`git shortlog`) et `git blame` attribuent son travail à deux personnes | `.mailmap` (étape d'approfondissement) |
| 6 | **Liste de tâches dans un fichier** | `notes.txt` (« à faire : README, tests, version 1.0 ») | Personne ne la suit, pas de responsable ni de critère de fin | Transformer chaque point en issue GitHub, supprimer `notes.txt` |
| 7 | **Branche morte** | `test-marc` (commit `2ad32f2` « wip », ajoute `// essai` à `Stock.java`) | Branche oubliée qui ne porte qu'un commentaire d'essai ; elle encombre et laisse croire à un travail en cours | Vérifier `git log main..test-marc`, puis la supprimer en local et sur GitHub |
| 8 | **Deux branches modifient la même ligne** | `nouvelle-tva` (`86f08d2`, taux 1.055) et `arrondi` (`9be6c19`, arrondi à 2 décimales) sur `Panier.totalTtc()` | Conflit garanti à la fusion ; il faut décider quelle règle métier est la bonne | Fusion par Pull Request, résolution justifiée (J3) |
| 9 | **Aucune documentation** | pas de `README.md`, `CONTRIBUTING.md`, `LICENSE` | On ne sait pas à quoi sert le projet, comment le compiler, ni sous quelles conditions le réutiliser | Les ajouter au J1 |
| 10 | **Pas de `.gitignore`** | racine | C'est ce qui a laissé passer `.env`, `target/` et `.bak` | Ajouter un `.gitignore` Java |
| 11 | **Aucune version publiée** | pas de tag, pas de changelog | Impossible de dire ce qui est livré ni de revenir à une version connue | `CHANGELOG.md`, tag annoté `v1.0.0`, release GitHub (J4) |
| 12 | **Taux de TVA en dur et `double` pour de l'argent** | `src/Panier.java` : `total * 1.20` | Nombre magique ; les `double` donnent des montants comme `18.599999999999998` | Constante nommée et arrondi au centime (résolu avec le conflit du J3) ; passage à `BigDecimal` noté hors périmètre v1.0.0 |
| 13 | **Aucun test** | tout le projet | Rien ne prouve que `totalTtc()` ou `sortir()` donnent le bon résultat | Hors périmètre v1.0.0, noté comme suite |

## Hash cités

L'audit a été relevé **avant** la purge du secret. `git filter-repo` a réécrit tous les commits à partir de « fix » :
les hash du tableau sont ceux de l'historique **publié**. Correspondance :

| Commit | Hash relevé à l'audit | Hash publié |
|--------|-----------------------|-------------|
| `fix` (ajout de `.env`) | `9566e4a` | aucun : il ne contenait que `.env`, devenu vide, `filter-repo` l'a supprimé |
| `fix 2` | `82f19e5` | `ba69647` |
| `wip` (branche `test-marc`) | `a6a245a` | `2ad32f2`, plus accessible sur GitHub depuis la suppression de `test-marc` (#4, PR #14) ; son contenu est noté dans `journal.md` |
| `taux` (branche `nouvelle-tva`) | `f4e2001` | `86f08d2`, intégré à `main` par la PR #15 |
| `ça marche ???` (branche `arrondi`) | `9d3e763` | `9be6c19`, intégré à `main` par la PR #15 |

## Le secret : ce qu'on fait

1. Commit de tout le travail en cours (`git filter-repo` écrase les modifications non commitées).
2. `git filter-repo --invert-paths --path .env --force` : réécrit les commits de **toutes** les branches sans `.env`.
3. `.env` dans `.gitignore`, pour qu'il ne revienne pas par un `git add .`.
4. `.env.example` versionné, avec les noms des variables mais sans valeur.
5. Vérification : `git log --all -- .env` ne renvoie rien.

On peut le faire sans risque **maintenant** parce que personne n'a encore cloné le dépôt.

## Si le dépôt avait déjà été public

Réécrire l'historique ne suffit plus : la clé a pu être copiée par n'importe qui (clones, forks, caches, robots qui scannent GitHub).
Il aurait fallu en plus :

1. **Révoquer et remplacer la clé** chez le fournisseur de paiement, immédiatement : c'est la seule mesure qui rend la fuite inoffensive.
2. Vérifier dans les journaux du fournisseur si la clé a été utilisée entre la fuite et la révocation.
3. Réécrire l'historique, puis `git push --force --all` et `--tags`, et prévenir tous les contributeurs : ils doivent recloner, sinon un ancien clone repousse le secret.
4. Demander au support GitHub de purger les vues en cache et les références des Pull Requests, et vérifier les forks.
5. Activer le *secret scanning* et la *push protection* de GitHub pour bloquer la prochaine fuite au moment du push.

# Journal de bord — inventaire-legacy

## J1 — Audit

**16/12/2026 11:23** — Dépôt généré avec `bash creer-depot.sh`.

Hash du premier commit (`git rev-list --max-parents=0 HEAD`) :

```
91a49ec5a67a22ef3c5960d421a674932b0fc799
```

Ce hash est propre à notre binôme : le commit racine contient `.depot` (identifiant de build aléatoire).
Il ne contient pas `.env`, donc il ne change pas quand on réécrit l'historique pour retirer le secret.

**11:24** — Premier tour du dépôt : 9 commits sur 4 branches (`main`, `test-marc`, `nouvelle-tva`, `arrondi`),
3 identités d'auteur pour 2 personnes, un `.env` commité, du binaire dans `target/`. Détail dans `AUDIT.md`.

**11:25** — Secret retiré de tout l'historique, avant toute publication :

```
git log --all --oneline -- .env      # avant : 9566e4a fix
git filter-repo --invert-paths --path .env --force
git log --all --oneline -- .env      # après : rien
```

Le commit `fix` ne contenait que `.env` : devenu vide, `filter-repo` l'a supprimé. Tous les commits suivants
ont changé de hash, sur toutes les branches. Le commit racine `91a49ec` est inchangé, comme prévu.

**11:44** — `AUDIT.md` committé. Pause de midi.

**13:21** — Reprise : `.gitignore` (ignore `.env`, `target/`, `*.bak`) et `.env.example` sans valeur.

**13:49** — Fin du J1. `main` contient `AUDIT.md`, `README.md`, `CONTRIBUTING.md`, `LICENSE`, `.gitignore`, `.env.example`.
`target/`, `src/Panier.java.bak` et `notes.txt` sont encore suivis : chantiers du J2, à traiter par issue et Pull Request.
`javac src/*.java` compile, `git log --all -- .env` ne renvoie rien. En attente de validation avant de publier.

## J2 — Organiser

**14:00** — (Baptiste) Dépôt publié : `gh repo create --public --source .`, puis `git push --all origin` (4 branches).
Malo ajouté en collaborateur (droit *write*), invitation acceptée.

**14:01** — `main` protégée par le ruleset `protection-main` : Pull Request obligatoire avec 1 approbation,
conversations résolues, suppression et force-push interdits, aucun contournement (même pour l'admin).
Vérifié : un `git push origin main` direct est refusé (`GH013: Changes must be made through a pull request`).

**14:02** — Milestone `v1.0.0`, labels `nettoyage`, `conflit`, `release`, `organisation`, board GitHub Projects
« inventaire-legacy — v1.0.0 » à trois colonnes (À faire, En cours, Fait). Issues #1 à #5 créées, chacune avec un critère de fin.

**14:05** — Étape 15, essai sur une copie jetable (`git clone --no-local inventaire-legacy essai`, jamais poussée) :

```
git log --all --oneline -- target            # avant : ba69647 fix 2
git filter-repo --invert-paths --path target --path src/Panier.java.bak --force
git log --all --oneline -- target            # après : rien
```

Le commit `fix 2` disparaît (il ne contenait que ces fichiers) et tous les commits suivants changent de hash ;
`filter-repo` retire aussi le remote `origin` de la copie, pour qu'on ne la pousse pas par erreur.
Cette réécriture aurait été **sans danger au J1**, en même temps que la purge de `.env` et avant le `git push --all` de 14:00 :
personne n'avait encore récupéré le dépôt. Depuis, le binôme a cloné : réécrire casserait nos clones et nos branches.

**15:22** — Reprise après une interruption (ordinateur en veille) : issues #6 à #9 créées et ajoutées au board.

**15:25** — PR #10 (modèle de Pull Request et `CODEOWNERS`, issue #3), approuvée par Malo à 15:30, fusionnée à 15:32.

**15:36** — (Malo) Clone du dépôt publié. `target/` et `src/Panier.java.bak` retirés du suivi par `git rm --cached`,
sans réécrire l'historique (issue #1).

**15:47** — (Baptiste) `notes.txt` supprimé : « README » est fait (J1), « version 1.0 » est le milestone `v1.0.0`,
« tests » devient l'issue #12, hors milestone (pas dans le périmètre de la 1.0.0).

**16:02** — (Malo) Branche morte `test-marc` vérifiée avant suppression :

```
git log --oneline main..origin/test-marc     # 2ad32f2 wip
git diff main...origin/test-marc             # +// essai  (fin de src/Stock.java)
```

Un seul commit, qui n'ajoute qu'un commentaire d'essai : rien à récupérer. Branche à supprimer sur GitHub et en local.

## J3 — Trancher un conflit

**16:15** — (Baptiste) **Avant de fusionner.** Ce que je pense voir : `git diff main...origin/arrondi` et
`git diff main...origin/nouvelle-tva` modifient tous les deux la ligne `return total * 1.20;` de `Panier.totalTtc()`,
à partir du même commit (`816a27c`). Git ne peut pas choisir : conflit attendu sur cette ligne.

- `nouvelle-tva` (Marc, `86f08d2` « taux ») : `return total * 1.055;`, soit une TVA à 5,5 % sur tout le panier.
- `arrondi` (Léa, `9be6c19` « ça marche ??? ») : `return Math.round(total * 1.20 * 100) / 100.0;`, soit 20 % arrondi au centime.

**Doit l'emporter : `arrondi`.** C'est le choix du commanditaire (20 % avec l'arrondi). 20 % est le taux normal,
alors que 5,5 % est un taux réduit (alimentation, livres) qui sous-facturerait le reste. Le commit « taux » ne donne
aucune raison. L'arrondi corrige un défaut réel : `18.599999999999998` affiché au lieu de `18.6`.

**16:42** — (Baptiste) `arrondi` et `nouvelle-tva` supprimées en local et sur GitHub après vérification :
`git log main..origin/arrondi` et `git log main..origin/nouvelle-tva` ne renvoient rien, tout est dans `main` par la PR #15.

**17:02** — (Baptiste) Relecture des jalons J1 à J3 : `AUDIT.md` citait les hash d'avant la purge du secret,
introuvables dans le dépôt publié. Correspondance ajoutée dans l'audit (issue #16).

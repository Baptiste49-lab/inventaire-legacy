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

# Journal de bord — inventaire-legacy

## J1 — Audit

**16/12/2026 11:23** — Dépôt généré avec `bash creer-depot.sh`.

Hash du premier commit (`git rev-list --max-parents=0 HEAD`) :

```
91a49ec5a67a22ef3c5960d421a674932b0fc799
```

Ce hash est propre à notre binôme : le commit racine contient `.depot` (identifiant de build aléatoire).
Il ne contient pas `.env`, donc il ne change pas quand on réécrit l'historique pour retirer le secret.

**11:26** — Premier tour du dépôt : 9 commits sur 4 branches (`main`, `test-marc`, `nouvelle-tva`, `arrondi`),
3 identités d'auteur pour 2 personnes, un `.env` commité, du binaire dans `target/`. Détail dans `AUDIT.md`.

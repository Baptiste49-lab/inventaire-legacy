# inventaire-legacy

Petit outil Java de gestion d'inventaire : un **panier** qui calcule un total TTC et un **stock** qui suit les entrées et sorties.

Projet repris et remis en état dans le cadre du TP 06 (module CI/CD). Les données sont factices.

## Prérequis

- JDK 17 ou plus récent (`javac -version`)
- Pas de Maven ni de Gradle : on compile directement avec `javac`

## Compiler et lancer

```bash
javac -d out src/*.java
java -cp out Panier
```

Le dossier `out/` est ignoré par Git.

## Configuration

Le module de paiement lit sa configuration dans un fichier `.env` qui **ne doit jamais être commité** :

```bash
cp .env.example .env   # puis renseigner les valeurs
```

## Structure

| Fichier | Rôle |
|---------|------|
| `src/Panier.java` | Ajout d'articles hors taxe, calcul du total TTC |
| `src/Stock.java` | Entrées et sorties de stock, refus d'une sortie supérieure au stock |
| `AUDIT.md` | État du dépôt à la reprise et plan de remise en état |
| `journal.md` | Journal de bord du binôme |
| `CONTRIBUTING.md` | Règles de contribution (branches, commits, Pull Requests) |

## Contribuer

Lire [CONTRIBUTING.md](CONTRIBUTING.md). Toute modification de `main` passe par une Pull Request revue.

## Licence

[MIT](LICENSE)

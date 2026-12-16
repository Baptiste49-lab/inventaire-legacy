# Contribuer à inventaire-legacy

Ces règles s'appliquent dès que le dépôt est publié sur GitHub. Avant cela (J1), on committe directement sur `main`.

## 1. Une issue d'abord

Tout chantier commence par une issue : un titre clair, un label, un **critère de fin** vérifiable, rattachée au milestone en cours.

## 2. Nommage des branches

```
<type>/<numéro-issue>-<description-courte>
```

- `type` : `feat`, `fix`, `docs`, `chore`, `refactor`, `test`
- description en minuscules, mots séparés par des tirets, sans accent

Exemples : `fix/3-arrondi-tva`, `chore/2-nettoyage-fichiers-generes`, `docs/7-changelog`.

On ne travaille jamais directement sur `main`.

## 3. Format des messages de commit

On suit [Conventional Commits](https://www.conventionalcommits.org/fr/) :

```
<type>: <description à l'impératif, en minuscules, sans point final>

[corps facultatif : pourquoi ce changement]

[pied facultatif : Closes #<numéro>]
```

| Type | Pour |
|------|------|
| `feat` | une nouvelle fonctionnalité |
| `fix` | une correction de bug |
| `docs` | la documentation seule |
| `chore` | l'outillage, la configuration, le ménage |
| `refactor` | une restructuration sans changement de comportement |
| `test` | l'ajout ou la correction de tests |

Bon : `fix: arrondit le total TTC au centime`
Mauvais : `fix`, `final VRAI`, `ça marche ???`

Un commit = un changement cohérent. Le code compile à chaque commit (`javac src/*.java`).

## 4. Règles de Pull Request

- Une Pull Request par issue, **qui ferme son issue** : `Closes #<numéro>` dans la description.
- Titre au format d'un message de commit.
- La description dit **quoi** et **pourquoi**, et comment vérifier.
- **Une approbation de l'autre membre du binôme** est obligatoire avant la fusion ; on ne fusionne pas sa propre PR sans revue.
- L'auteur traite chaque commentaire : correction ou réponse argumentée.
- `javac src/*.java` doit compiler sur la branche avant la fusion.
- En cas de conflit, la résolution est expliquée dans la description : ce que fait chaque version, ce qu'on garde, et sur quelle information on s'appuie.
- Une fois fusionnée, la branche est supprimée.

## 5. Secrets

Aucun secret dans le dépôt. La configuration locale va dans `.env` (ignoré) ; on documente les variables dans `.env.example`, sans valeur.

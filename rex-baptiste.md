# Retour d’expérience de Baptiste

## Ce que j’ai fait

J’ai résolu le conflit entre `arrondi` et `nouvelle-tva` en appliquant la décision
du commanditaire : calculer la TVA à 20 % sur le total hors taxe, puis arrondir
le résultat au centime. J’ai aussi corrigé dans l’audit les références aux
commits qui avaient changé après la purge du `.env`.

Preuves : [résolution du conflit](https://github.com/Baptiste49-lab/inventaire-legacy/pull/15)
et [correction de l’audit](https://github.com/Baptiste49-lab/inventaire-legacy/pull/17).

## Ce qui a coincé

Après la purge, certains hash cités dans l’audit ne permettaient plus de
retrouver les commits dans le dépôt publié. Il a fallu reprendre ces références
pour que mon binôme puisse vérifier les constats de l’audit.

## Ce que je referais autrement

Après une réécriture de l’historique, je vérifierais chaque hash cité dans
l’audit depuis un clone frais avant d’envoyer la documentation en revue.

# Retour d’expérience de Malo

## Ce que j’ai fait

J’ai retiré du suivi Git le dossier `target/` et la sauvegarde `Panier.java.bak`.
J’ai ensuite examiné la branche `test-marc` et consigné le résultat dans le
journal. Pour la livraison, j’ai relu et approuvé les notes de version.

Preuves : [nettoyage des fichiers](https://github.com/Baptiste49-lab/inventaire-legacy/pull/11),
[vérification de test-marc](https://github.com/Baptiste49-lab/inventaire-legacy/pull/14)
et [ma revue des notes de version](https://github.com/Baptiste49-lab/inventaire-legacy/pull/18#pullrequestreview-6410929759).

## Ce qui a coincé

La branche `test-marc` contenait un commit absent de `main`. Avant de proposer
sa suppression, il fallait déterminer ce qu’on risquait de perdre. La lecture
du diff a montré que ce commit ajoutait seulement un commentaire de test.

## Ce que je referais autrement

Dès l’audit, je noterais pour chaque branche à nettoyer le hash de son dernier
commit et ce qu’elle apporte par rapport à `main`. Mon binôme pourrait ainsi
vérifier la décision de suppression directement depuis la PR.

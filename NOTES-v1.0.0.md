# inventaire-legacy v1.0.0

Cette première version permet d’additionner les prix hors taxe d’un panier et de suivre les entrées et sorties de stock. Une sortie supérieure au stock disponible est refusée.

## Essayer le panier

Avec un JDK 17 ou ultérieur, exécuter depuis la racine du dépôt :

```bash
javac -d out src/*.java
java -cp out Panier
```

L’exemple additionne 10,00 et 5,50 hors taxe. La TVA de 20 % s’applique au total de 15,50, puis le résultat est arrondi au centime. La console affiche `18.6`, soit 18,60 TTC.

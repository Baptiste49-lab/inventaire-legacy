# Journal des modifications

## [1.0.0]

### Ajouté

- Première version du panier et du stock. Le panier additionne les prix hors taxe. Le stock suit les entrées et les sorties et refuse une sortie supérieure à la quantité disponible.
- Instructions de compilation avec le JDK 17 ou ultérieur et exemple de configuration sans valeur dans ".env.example".

### Corrigé

- Le panier applique le taux de TVA de 20 % à la somme hors taxe, puis arrondit le total TTC au centime. Deux articles à 10,00 et 5,50 donnent un total de 18,60.

### Sécurité

- Le fichier de configuration local ".env" a été retiré de l’historique avant publication et figure dans les exclusions Git.

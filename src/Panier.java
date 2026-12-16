public class Panier {
    // Taux normal de TVA, appliqué à tous les produits de l'inventaire.
    private static final double TAUX_TVA = 0.20;

    private double total;

    public void ajouter(double prixHt) {
        total += prixHt;
    }

    public double totalTtc() {
        return Math.round(total * (1 + TAUX_TVA) * 100) / 100.0;
    }

    public static void main(String[] args) {
        Panier panier = new Panier();
        panier.ajouter(10.0);
        panier.ajouter(5.5);
        System.out.println(panier.totalTtc());
    }
}

public class Main {

    // === Classe interne Quadrilatere ===
    static class Quadrilatere {

        private double longueur;
        private double largeur;

        // Constructeur par défaut
        public Quadrilatere() {
            this.longueur = 1.0;
            this.largeur = 1.0;
        }

        // Constructeur avec paramètres
        public Quadrilatere(double longueur, double largeur) {
            this.longueur = longueur;
            this.largeur = largeur;
        }

        // Méthode surface
        public double surface() {
            return longueur * largeur;
        }

        // Méthode périmètre
        public double perimetre() {
            return 2 * (longueur + largeur);
        }

        public String toString() {
            return "Quadrilatere { longueur=" + longueur + ", largeur=" + largeur + " }";
        }
    }

    // === MAIN ===
    public static void main(String[] args) {

        // Quadrilatère créé avec le constructeur par défaut
        Quadrilatere q1 = new Quadrilatere();

        // Quadrilatère créé avec des paramètres
        Quadrilatere q2 = new Quadrilatere(4.0, 6.0);

        // Affichage
        System.out.println("Quadrilatere 1 : " + q1);
        System.out.println("  Surface  : " + q1.surface());
        System.out.println("  Perimetre : " + q1.perimetre());
        System.out.println();

        System.out.println("Quadrilatere 2 : " + q2);
        System.out.println("  Surface  : " + q2.surface());
        System.out.println("  Perimetre : " + q2.perimetre());
    }
}

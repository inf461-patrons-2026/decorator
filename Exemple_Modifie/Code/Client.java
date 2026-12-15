public class Client {
    public static void main(String[] args) {
        System.out.println("=== Exemple modifie : Decorator (scroll + luminosite) ===");

        Widget simple = new TextView("Bonjour INF461");
        simple.dessiner();

        System.out.println();
        System.out.println("--- Defilement horizontal + vertical ---");
        Widget scrollHV = new VerticalScrollBar(
                new HorizontalScrollBar(new TextView("Texte long qui depasse la zone d'affichage")));
        scrollHV.dessiner();

        System.out.println();
        System.out.println("--- Luminosite augmentee ---");
        Widget lumineux = new Luminosity(new TextView("Document clair"), 30);
        lumineux.dessiner();

        System.out.println();
        System.out.println("--- Luminosite diminuee + bordure + scroll vertical ---");
        Widget complet = new Luminosity(
                new Border(new VerticalScrollBar(new TextView("Document sombre")), 2), -20);
        complet.dessiner();
    }
}

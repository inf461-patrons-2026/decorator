public class Client {
    public static void main(String[] args) {
        System.out.println("=== Exemple du cours : Decorator (fenetre texte) ===");
        Widget fenetreSimple = new TextView("Bonjour INF461");
        fenetreSimple.dessiner();

        System.out.println();
        System.out.println("--- Fenetre avec defilement ---");
        Widget fenetreScroll = new ScrollBar(new TextView("Texte long qui depasse la zone d'affichage"));
        fenetreScroll.dessiner();

        System.out.println();
        System.out.println("--- Fenetre avec bordure et defilement ---");
        Widget fenetreComplete = new Border(new ScrollBar(new TextView("Document important")), 3);
        fenetreComplete.dessiner();
    }
}

public class Border extends Decorateur {
    private int largeur;

    public Border(Widget widget, int largeur) {
        super(widget);
        this.largeur = largeur;
    }

    @Override
    public void dessiner() {
        super.dessiner();
        System.out.println(" + ajout d'une bordure de largeur " + largeur);
    }
}

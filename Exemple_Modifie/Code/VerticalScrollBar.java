public class VerticalScrollBar extends Decorateur {

    public VerticalScrollBar(Widget widget) {
        super(widget);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        System.out.println(" + ajout d'une barre de defilement vertical");
    }
}

public class HorizontalScrollBar extends Decorateur {

    public HorizontalScrollBar(Widget widget) {
        super(widget);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        System.out.println(" + ajout d'une barre de defilement horizontal");
    }
}

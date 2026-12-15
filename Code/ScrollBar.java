public class ScrollBar extends Decorateur {

    public ScrollBar(Widget widget) {
        super(widget);
    }

    @Override
    public void dessiner() {
        super.dessiner();
        System.out.println(" + ajout d'une barre de defilement");
    }
}

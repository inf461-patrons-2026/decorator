public abstract class Decorateur extends Widget {
    protected Widget widget;

    public Decorateur(Widget widget) {
        this.widget = widget;
    }

    @Override
    public void dessiner() {
        widget.dessiner();
    }
}

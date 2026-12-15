public class Luminosity extends Decorateur {
    private int niveau;

    public Luminosity(Widget widget, int niveau) {
        super(widget);
        this.niveau = niveau;
    }

    @Override
    public void dessiner() {
        super.dessiner();
        if (niveau >= 0) {
            System.out.println(" + augmentation de la luminosite de " + niveau + "%");
        } else {
            System.out.println(" + diminution de la luminosite de " + Math.abs(niveau) + "%");
        }
    }
}

public class TextView extends Widget {
    private String texte;

    public TextView(String texte) {
        this.texte = texte;
    }

    @Override
    public void dessiner() {
        System.out.println("Affichage du texte : " + texte);
    }
}

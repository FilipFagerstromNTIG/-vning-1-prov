public class Säljare extends Anställd {
    private int antalSåldaEnheter;

    public Säljare(String namn, int måndadslön) {
        super(namn, måndadslön);
        this.antalSåldaEnheter = 0;
    }

    @Override
    public void arbeta() {
        this.antalSåldaEnheter += 10;
        System.out.println(this.namn + " gör saker och har sålt " + this.antalSåldaEnheter + " enheter totalt.");
    }
}

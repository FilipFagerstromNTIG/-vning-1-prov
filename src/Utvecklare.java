public class Utvecklare extends Anställd {
    private String programmeringsspråk;
    private int antalRaderKod;

    public Utvecklare(String namn, int månadslön, String programmeringsspråk) {
        super(namn, månadslön);
        this.programmeringsspråk = programmeringsspråk;
        this.antalRaderKod = 0;
    }

    @Override
    public void arbeta() {
        this.antalRaderKod += 300;
        System.out.println(this.namn + " gör saker och har skrivit " + this.antalRaderKod + " rader kod totalt och kodar i " + this.programmeringsspråk + ".");
    }
}

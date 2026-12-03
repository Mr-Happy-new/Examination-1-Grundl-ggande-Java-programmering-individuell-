public class Bil extends Parkering {
    private static final int TIMTAXA = 25; // Konstant timtaxa för bil

    public Bil(String registreringsnummer, int parkeradeTimmar) {
        super(registreringsnummer, parkeradeTimmar); // Skickar vidare till superklassens konstruktor
    }

    @Override // Egen utskrift och kostnadsberäkning för bil
    public void skrivUtInfo() {
        int totalkostnad = getParkeradeTimmar() * TIMTAXA;
        System.out.println("Bil (" + getRegistreringsnummer() + ") - Standardplats: "
                + getParkeradeTimmar() + "h (" + TIMTAXA + " kr/h) = " + totalkostnad + " kr.");
    }
}

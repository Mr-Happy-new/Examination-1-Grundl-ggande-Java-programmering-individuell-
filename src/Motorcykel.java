public class Motorcykel extends Parkering {
    private static final int TIMTAXA = 15; // Konstant timtaxa för motorcykel

    public Motorcykel(String registreringsnummer, int parkeradeTimmar) {
        super(registreringsnummer, parkeradeTimmar); // Skickar vidare till superklassens konstruktor
    }

    @Override // Egen utskrift och kostnadsberäkning för motorcykel
    public void skrivUtInfo() {
        int totalkostnad = getParkeradeTimmar() * TIMTAXA;
        System.out.println("Motorcykel (" + getRegistreringsnummer() + ") - MC-ruta: "
                + getParkeradeTimmar() + "h (" + TIMTAXA + " kr/h) = " + totalkostnad + " kr.");
    }
}

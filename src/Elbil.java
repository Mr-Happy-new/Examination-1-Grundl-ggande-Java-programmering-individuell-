public class Elbil extends Parkering {
    private static final int TIMTAXA = 35; // Konstant timtaxa för elbil
    private final int laddningseffektKw; // Eget final-fält för laddplatsens effekt

    public Elbil(String registreringsnummer, int parkeradeTimmar, int laddningseffektKw) {
        super(registreringsnummer, parkeradeTimmar); // Skickar grundvärden till Parkering
        this.laddningseffektKw = laddningseffektKw;
    }

    public int getLaddningseffektKw() {
        return laddningseffektKw;
    }

    @Override // Egen utskrift med laddningseffekt och totalkostnad
    public void skrivUtInfo() {
        int totalkostnad = getParkeradeTimmar() * TIMTAXA;
        System.out.println("Elbil (" + getRegistreringsnummer() + ") - Laddplats (" + laddningseffektKw + " kW): "
                + getParkeradeTimmar() + "h (" + TIMTAXA + " kr/h) = " + totalkostnad + " kr.");
    }
}

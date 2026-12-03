// Abstrakt superklass: ingen "allmän parkering" skapas utan super(...)
public abstract class Parkering {
    private final String registreringsnummer; // final: sätts i konstruktor, ändras ej sen
    private int parkeradeTimmar; // private: ändras bara via setter med regel
    private static int antalParkeringar = 0; // static räknare: delas av hela klassen

    public Parkering(String registreringsnummer, int parkeradeTimmar) {
        this.registreringsnummer = registreringsnummer;
        // Säkerställer startvärde  0 om ogiltigt antal skickas in
        if (parkeradeTimmar > 0) {
            this.parkeradeTimmar = parkeradeTimmar;
        } else {
            this.parkeradeTimmar = 1;
        }
        antalParkeringar++; // Ökar totala antalet parkeringar med 1
    }

    // Getters: låter andra klasser läsa fälten trots att de är private
    public String getRegistreringsnummer() {
        return registreringsnummer;
    }

    public int getParkeradeTimmar() {
        return parkeradeTimmar;
    }

    public static int getAntalParkeringar() {
        return antalParkeringar;
    }

    // Regel: timmar måste vara större än 0, annars stoppas ändringen
    public void setParkeradeTimmar(int nyaTimmar) {
        if (nyaTimmar > 0) {
            this.parkeradeTimmar = nyaTimmar;
        } else {
            System.out.println("Kan inte sätta antal timmar till " + nyaTimmar + ". Timmarna är fortfarande " + this.parkeradeTimmar + " h.");
        }
    }

    // Abstrakt metod: tvingar varje subklass att skriva sin egen version
    public abstract void skrivUtInfo();
}
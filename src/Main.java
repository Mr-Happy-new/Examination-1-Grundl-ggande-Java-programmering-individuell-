import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Skapar objekt av subklasserna (Bil,Motorcykel och Elbil)
        Bil bil1 = new Bil("Mustang 1969", 3);
        Motorcykel mc1 = new Motorcykel("Kawasaki Ninja", 2);
        Elbil elbil1 = new Elbil("Polestar", 4, 22);

        // Lista av superklassens typ så alla sorter kan ligga i samma lista
        ArrayList<Parkering> parkeringshus = new ArrayList<>();
        parkeringshus.add(bil1);
        parkeringshus.add(mc1);
        parkeringshus.add(elbil1);

        // For-loop som skickar varje objekt till samma polymorfa metod
        System.out.println("--- Aktiva parkeringar i huset ---");
        for (Parkering p : parkeringshus) {
            skrivUtParkering(p);
        }

        // Testar inkapslingsregeln: 0 timmar stoppas, värdet förblir oförändrat
        System.out.println("\n--- Testar regel för ogiltiga timmar ---");
        bil1.setParkeradeTimmar(0);

        // Skriver ut static-räknaren via klassnamnet Parkering
        System.out.println("\nTotalt antal parkeringar registrerade: " + Parkering.getAntalParkeringar());
    }

    // Polymorf metod: tar superklassen och anropar subklassens egna skrivUtInfo()
    public static void skrivUtParkering(Parkering p) {
        p.skrivUtInfo();
    }
}
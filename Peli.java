import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Set;

// Ohjaa pelin kulkua ja lukee pelaajan syötteet.
public class Peli {
    private static final int ALKURAHAT = 100;

    private final Scanner lukija = new Scanner(System.in);
    private final Pelaaja pelaaja = new Pelaaja(ALKURAHAT);

    public static void main(String[] args) {
        new Peli().kaynnista();
    }

    // Pelaa kierroksia, kunnes pelaaja lopettaa tai rahat loppuvat.
    private void kaynnista() {
        System.out.println("Tervetuloa pokeriin! Sinulla on " + ALKURAHAT + " euroa.");

        try {
            do {
                pelaaKierros();
            } while (pelaaja.getRahat() > 0 && haluaaJatkaa());
        } catch (NoSuchElementException e) {
            System.out.println("\nSyöte päättyi.");
        }

        if (pelaaja.getRahat() == 0) {
            System.out.println("Rahat loppuivat.");
        }
        System.out.println("Peli päättyi. Lopulliset rahat: " + pelaaja.getRahat() + " euroa.");
    }

    // Yksi kierros: panos, jako, vaihto ja voiton maksu.
    private void pelaaKierros() {
        int panos = kysyPanos();
        pelaaja.maksa(panos);

        Korttipakka pakka = new Korttipakka();
        Kasi kasi = new Kasi(pakka);
        System.out.println("\nKätesi:\n" + kasi);

        Set<Integer> vaihdettavat = kysyVaihdettavat();
        if (!vaihdettavat.isEmpty()) {
            kasi.vaihda(vaihdettavat, pakka);
            System.out.println("\nUusi kätesi:\n" + kasi);
        }

        KadenArvo tulos = KadenArvioija.arvioi(kasi.getKortit());
        int voitto = tulos.getKerroin() * panos;
        pelaaja.lisaaVoitto(voitto);
        System.out.println(tulos + "! Voitit " + voitto + " euroa.");
        System.out.println("Rahaa nyt: " + pelaaja.getRahat() + " euroa.");
    }

    // Kysyy panosta, kunnes se on kelvollinen.
    private int kysyPanos() {
        while (true) {
            System.out.print("\nAnna panos (1-" + pelaaja.getRahat() + "): ");
            try {
                int panos = Integer.parseInt(lueRivi());
                if (panos >= 1 && panos <= pelaaja.getRahat()) return panos;
            } catch (NumberFormatException e) {
                // Ei ollut luku, kysytään uudelleen
            }
            System.out.println("Virheellinen panos.");
        }
    }

    // Palauttaa vaihdettavien korttien paikat (0-4).
    private Set<Integer> kysyVaihdettavat() {
        while (true) {
            System.out.print("Vaihdettavat kortit (esim. 1 3 4, Enter = ei vaihtoa): ");
            String rivi = lueRivi();
            Set<Integer> paikat = new LinkedHashSet<>();
            if (rivi.isEmpty()) return paikat;

            boolean kelpaa = true;
            for (String osa : rivi.split("[\\s,]+")) {
                if (osa.matches("[1-5]")) {
                    paikat.add(Integer.parseInt(osa) - 1);
                } else {
                    kelpaa = false;
                }
            }
            if (kelpaa && paikat.size() <= Kasi.MAX_VAIHTO) return paikat;
            System.out.println("Anna 1-" + Kasi.MAX_VAIHTO + " numeroa väliltä 1-" + Kasi.KOKO + ", välilyönnillä erotettuina.");
        }
    }

    // Palauttaa true, jos pelaaja haluaa uuden jaon.
    private boolean haluaaJatkaa() {
        while (true) {
            System.out.print("Uusi jako? (k/e): ");
            String vastaus = lueRivi();
            if (vastaus.equalsIgnoreCase("k")) return true;
            if (vastaus.equalsIgnoreCase("e")) return false;
        }
    }

    // Lukee rivin ja poistaa ylimääräiset välit.
    private String lueRivi() {
        return lukija.nextLine().trim();
    }
}
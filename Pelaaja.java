// Pitää kirjaa pelaajan rahoista.
public class Pelaaja {
    private int rahat;

    public Pelaaja(int alkurahat) {
        rahat = alkurahat;
    }

    public int getRahat() {
        return rahat;
    }

    // Vähentää panoksen. Enempää kuin rahaa on ei voi maksaa.
    public void maksa(int summa) {
        if (summa < 1 || summa > rahat) {
            throw new IllegalArgumentException("Virheellinen summa: " + summa);
        }
        rahat -= summa;
    }

    // Lisää voiton pelaajan rahoihin.
    public void lisaaVoitto(int summa) {
        rahat += summa;
    }
}
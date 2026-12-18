// Voittavat yhdistelmät ja niiden voitot panoksella 1.
public enum KadenArvo {
    EI_VOITTOA("Ei voittoa", 0),
    KAKSI_PARIA("Kaksi paria", 3),
    KOLMOSET("Kolmoset", 3),
    SUORA("Suora", 4),
    VARI("Väri", 5),
    TAYSKASI("Täyskäsi", 10),
    NELOSET("Neloset", 15),
    VARISUORA("Värisuora", 30);

    private final String nimi;
    private final int kerroin;

    KadenArvo(String nimi, int kerroin) {
        this.nimi = nimi;
        this.kerroin = kerroin;
    }

    public int getKerroin() {
        return kerroin;
    }

    @Override
    public String toString() {
        return nimi;
    }
}
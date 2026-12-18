// Kortin maa.
public enum Maa {
    HERTTA("Hertta"), RUUTU("Ruutu"), RISTI("Risti"), PATA("Pata");

    private final String nimi;

    Maa(String nimi) {
        this.nimi = nimi;
    }

    @Override
    public String toString() {
        return nimi;
    }
}
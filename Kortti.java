import java.util.Objects;

// Yksi pelikortti. Arvo on 2-14, jossa 11 = J, 12 = Q, 13 = K ja 14 = A.
public class Kortti implements Comparable<Kortti> {
    public static final int PIENIN_ARVO = 2;
    public static final int ASSA = 14;
    private static final String[] KUVAT = {"J", "Q", "K", "A"};

    private final Maa maa;
    private final int arvo;

    // Luo kortin ja tarkistaa, että arvo on sallittu.
    public Kortti(Maa maa, int arvo) {
        if (arvo < PIENIN_ARVO || arvo > ASSA) {
            throw new IllegalArgumentException("Virheellinen arvo: " + arvo);
        }
        this.maa = maa;
        this.arvo = arvo;
    }

    public Maa getMaa() {
        return maa;
    }

    public int getArvo() {
        return arvo;
    }

    // Järjestää ensisijaisesti arvon ja toissijaisesti maan mukaan.
    @Override
    public int compareTo(Kortti toinen) {
        if (arvo != toinen.arvo) {
            return Integer.compare(arvo, toinen.arvo);
        }
        return maa.compareTo(toinen.maa);
    }

    // Kortit ovat samat, jos maa ja arvo ovat samat.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Kortti)) return false;
        Kortti k = (Kortti) o;
        return arvo == k.arvo && maa == k.maa;
    }

    @Override
    public int hashCode() {
        return Objects.hash(maa, arvo);
    }

    // Esimerkiksi "Hertta A".
    @Override
    public String toString() {
        String merkki = arvo <= 10 ? String.valueOf(arvo) : KUVAT[arvo - 11];
        return maa + " " + merkki;
    }
}
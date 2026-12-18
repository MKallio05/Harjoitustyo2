import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// 52 kortin sekoitettu pakka.
public class Korttipakka {
    private final List<Kortti> kortit = new ArrayList<>();

    // Luo kaikki kortit ja sekoittaa ne.
    public Korttipakka() {
        for (Maa maa : Maa.values()) {
            for (int arvo = Kortti.PIENIN_ARVO; arvo <= Kortti.ASSA; arvo++) {
                kortit.add(new Kortti(maa, arvo));
            }
        }
        Collections.shuffle(kortit);
    }

    // Poistaa pakasta päällimmäisen kortin ja palauttaa sen.
    public Kortti jaa() {
        if (kortit.isEmpty()) {
            throw new IllegalStateException("Pakka on tyhjä");
        }
        return kortit.remove(kortit.size() - 1);
    }
}
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

// Pelaajan viiden kortin käsi.
public class Kasi {
    public static final int KOKO = 5;
    public static final int MAX_VAIHTO = 4;
    private final List<Kortti> kortit = new ArrayList<>();

    // Jakaa uuden käden pakasta.
    public Kasi(Korttipakka pakka) {
        for (int i = 0; i < KOKO; i++) {
            kortit.add(pakka.jaa());
        }
        Collections.sort(kortit);
    }

    // Vaihtaa annetuissa paikoissa (0-4) olevat kortit uusiin.
    public void vaihda(Set<Integer> paikat, Korttipakka pakka) {
        if (paikat.size() > MAX_VAIHTO) {
            throw new IllegalArgumentException("Liikaa vaihdettavia kortteja");
        }
        for (int paikka : paikat) {
            kortit.set(paikka, pakka.jaa());
        }
        Collections.sort(kortit);
    }

    /** Palauttaa kortit listana, jota ei voi muuttaa. */
    public List<Kortti> getKortit() {
        return Collections.unmodifiableList(kortit);
    }

    // Numeroi kortit, jotta pelaaja voi valita vaihdettavat.
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < kortit.size(); i++) {
            sb.append("  ").append(i + 1).append(") ").append(kortit.get(i)).append('\n');
        }
        return sb.toString();
    }
}
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Tunnistaa, mikä pokeriyhdistelmä viidessä kortissa on.
public final class KadenArvioija {

    private KadenArvioija() {
    }

    // Palauttaa arvokkaimman yhdistelmän, joka korteista löytyy.
    public static KadenArvo arvioi(List<Kortti> kortit) {
        List<Kortti> jarjestetty = new ArrayList<>(kortit);
        Collections.sort(jarjestetty);

        boolean vari = onVari(jarjestetty);
        boolean suora = onSuora(jarjestetty);

        // Lasketaan, montako kappaletta kutakin arvoa on
        int[] maarat = new int[Kortti.ASSA + 1];
        for (Kortti k : jarjestetty) {
            maarat[k.getArvo()]++;
        }
        int parit = 0;
        boolean kolmoset = false;
        boolean neloset = false;
        for (int maara : maarat) {
            if (maara == 2) parit++;
            if (maara == 3) kolmoset = true;
            if (maara == 4) neloset = true;
        }

        // Tarkistetaan arvokkaimmasta alkaen
        if (vari && suora) return KadenArvo.VARISUORA;
        if (neloset) return KadenArvo.NELOSET;
        if (kolmoset && parit == 1) return KadenArvo.TAYSKASI;
        if (vari) return KadenArvo.VARI;
        if (suora) return KadenArvo.SUORA;
        if (kolmoset) return KadenArvo.KOLMOSET;
        if (parit == 2) return KadenArvo.KAKSI_PARIA;
        return KadenArvo.EI_VOITTOA;
    }

    // Väri: kaikki kortit ovat samaa maata.
    private static boolean onVari(List<Kortti> kortit) {
        for (Kortti k : kortit) {
            if (k.getMaa() != kortit.get(0).getMaa()) return false;
        }
        return true;
    }

    // Kortit täytyy antaa järjestettynä. Ässä käy myös pienimpänä (A-2-3-4-5).
    private static boolean onSuora(List<Kortti> kortit) {
        boolean pieniSuora = kortit.get(0).getArvo() == 2
                && kortit.get(1).getArvo() == 3
                && kortit.get(2).getArvo() == 4
                && kortit.get(3).getArvo() == 5
                && kortit.get(4).getArvo() == Kortti.ASSA;
        if (pieniSuora) return true;

        for (int i = 1; i < kortit.size(); i++) {
            if (kortit.get(i).getArvo() != kortit.get(i - 1).getArvo() + 1) return false;
        }
        return true;
    }
}
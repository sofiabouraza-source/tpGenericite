import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;

public class Outils {

    // 1) afficherListe
    public static <T> void afficherListe(List<T> liste) {
        int i = 0;
        while (i < liste.size()) {
            System.out.println(liste.get(i));
            i++;
        }
    }

    // 2) filtrer
    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> resultat = new ArrayList<T>();

        int i = 0;
        while (i < liste.size()) {
            T element = liste.get(i);
            if (critere.test(element)) {
                resultat.add(element);
            }
            i++;
        }

        return resultat;
    }

    // 6.1) copierCollection
    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        for (T element : source) {
            destination.add(element);
        }
    }
}

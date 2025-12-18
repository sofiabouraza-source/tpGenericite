import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        // Étape 3 : Collections
        List<Media> mediasDisponibles = new ArrayList<Media>();
        Set<Membre> membres = new HashSet<Membre>();
        Map<Membre, List<Media>> emprunts = new HashMap<Membre, List<Media>>();

        // Création de médias
        Livre l1 = new Livre("Harry Potter", 2001, "J.K. Rowling", 350);
        Livre l2 = new Livre("Clean Code", 2008, "Robert C. Martin", 450);
        Livre l3 = new Livre("Un livre récent", 2015, "Alice Auteur", 200);

        CD c1 = new CD("Thriller", 1982, "Michael Jackson", 42);
        CD c2 = new CD("Random Access Memories", 2013, "Daft Punk", 74);

        mediasDisponibles.add(l1);
        mediasDisponibles.add(l2);
        mediasDisponibles.add(l3);
        mediasDisponibles.add(c1);
        mediasDisponibles.add(c2);

        // Création de membres
        Membre m1 = new Membre("Alice", 1);
        Membre m2 = new Membre("Amine", 2);
        Membre m3 = new Membre("Bob", 3);

        membres.add(m1);
        membres.add(m2);
        membres.add(m3);

        // Gestion des emprunts (simple)
        m1.emprunterMedia(l1);
        m1.emprunterMedia(c2);

        m2.emprunterMedia(l3);
        m2.emprunterMedia(c1);

        // Remplir la map
        emprunts.put(m1, m1.getMediasEmpruntes());
        emprunts.put(m2, m2.getMediasEmpruntes());

        // Affichage
        System.out.println("=== Médias disponibles ===");
        Outils.afficherListe(mediasDisponibles);

        // Étape 4 : filtrer Media après 2010
        System.out.println("\n=== Media publiés après 2010 ===");
        List<Media> apres2010 = Outils.filtrer(mediasDisponibles, media -> media.getAnneePublication() > 2010);
        Outils.afficherListe(apres2010);

        // Filtrer Membre dont nom commence par "A"
        System.out.println("\n=== Membres dont le nom commence par A ===");
        List<Membre> listeMembres = new ArrayList<Membre>();
        for (Membre m : membres) {
            listeMembres.add(m);
        }
        List<Membre> nomA = Outils.filtrer(listeMembres, membre -> membre.getNom().startsWith("A"));
        Outils.afficherListe(nomA);

        // Étape 5 : Tri Media (annee décroissante, puis titre)
        System.out.println("\n=== Tri Media (année desc, puis titre) ===");
        Comparator<Media> compMedia = new Comparator<Media>() {
            @Override
            public int compare(Media a, Media b) {
                if (a.getAnneePublication() < b.getAnneePublication()) return 1;
                if (a.getAnneePublication() > b.getAnneePublication()) return -1;
                return a.getTitre().compareTo(b.getTitre());
            }
        };

        mediasDisponibles.sort(compMedia);
        Outils.afficherListe(mediasDisponibles);

        // Comparateur spécifique Livre (auteur puis titre)
        System.out.println("\n=== Tri Livres (auteur, puis titre) ===");
        List<Livre> livres = new ArrayList<Livre>();
        livres.add(l1);
        livres.add(l2);
        livres.add(l3);

        Comparator<Livre> compLivre = new Comparator<Livre>() {
            @Override
            public int compare(Livre a, Livre b) {
                int res = a.getAuteur().compareTo(b.getAuteur());
                if (res != 0) return res;
                return a.getTitre().compareTo(b.getTitre());
            }
        };

        livres.sort(compLivre);
        Outils.afficherListe(livres);

        // Étape 6.2 : médias empruntés sans doublons
        System.out.println("\n=== Médias empruntés (sans doublons) ===");
        Set<Media> mediasEmpruntesSansDoublon = new HashSet<Media>();

        for (Membre m : emprunts.keySet()) {
            List<Media> liste = emprunts.get(m);
            int i = 0;
            while (i < liste.size()) {
                mediasEmpruntesSansDoublon.add(liste.get(i));
                i++;
            }
        }

        for (Media media : mediasEmpruntesSansDoublon) {
            System.out.println(media + " -> " + media.getDescription());
        }

        // Étape 6.3 : filtrage polymorphe (uniquement les Livre)
        System.out.println("\n=== Uniquement les Livres (filtrer polymorphe) ===");
        List<Media> seulementLivres = Outils.filtrer(mediasDisponibles, m -> m instanceof Livre);
        Outils.afficherListe(seulementLivres);
    }
}

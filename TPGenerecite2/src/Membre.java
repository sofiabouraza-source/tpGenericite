
import java.util.ArrayList;
import java.util.List;

public class Membre {

    private String nom;
    private int id;
    private List<Media> mediasEmpruntes;

    public Membre(String nom, int id) {
        this.nom = nom;
        this.id = id;
        this.mediasEmpruntes = new ArrayList<Media>();
    }

    public String getNom() {
        return nom;
    }

    public int getId() {
        return id;
    }

    public void emprunterMedia(Media media) {
        mediasEmpruntes.add(media);
    }

    public List<Media> getMediasEmpruntes() {
        return mediasEmpruntes;
    }

    @Override
    public String toString() {
        return "Membre {" + nom + ", " + id + "}";
    }

    // (simple) pour que Set<Membre> évite les doublons correctement
    @Override
    public boolean equals(Object o) {
        if (o == null) return false;
        if (!(o instanceof Membre)) return false;
        Membre autre = (Membre) o;
        return this.id == autre.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}

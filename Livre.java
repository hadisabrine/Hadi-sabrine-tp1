public class Livre {

    String titre;
    String auteur;
    int nbPages;
    double prix;
    boolean prixFixe;

    public Livre(String t, String a, int n) {
        titre = t;
        auteur = a;
        nbPages = n;
        prix = -1;
        prixFixe = false;
    }

    public Livre(String t, String a, int n, double p) {
        titre = t;
        auteur = a;
        nbPages = n;
        prix = p;
        prixFixe = true;
    }

    public void setPrix(double p) {
        if (prixFixe) {
            System.out.println("Erreur : prix deja fixe");
        } else {
            prix = p;
            prixFixe = true;
        }
    }

    public boolean prixFixe() {
        return prixFixe;
    }

    public String toString() {

        if (prix == -1)
            return titre + " - " + auteur + " - " + nbPages + " pages - Prix pas encore donne";

        return titre + " - " + auteur + " - " + nbPages + " pages - Prix : " + prix;
    }

    public int compare(Livre l) {

        if (nbPages == l.nbPages)
            return 0;

        if (nbPages > l.nbPages)
            return 1;

        return -1;
    }
}
public class Etagere {

    Livre[] livres;
    int nbLivres;

    public Etagere(int capacite) {
        livres = new Livre[capacite];
        nbLivres = 0;
    }

    public int getCapacite() {
        return livres.length;
    }

    public int getNbLivres() {
        return nbLivres;
    }

    public void ajouter(Livre l) {

        if (nbLivres < livres.length) {
            livres[nbLivres] = l;
            nbLivres++;
        } else {
            System.out.println("Etagere pleine");
        }
    }

    public Livre getLivre(int position) {

        if (position >= 1 && position <= nbLivres)
            return livres[position - 1];

        return null;
    }
}
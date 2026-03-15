public class ExLivre {

    public static void main(String[] args) {

        Livre li1 = new Livre("Les Miserables", "Victor Hugo", 1460);
        Livre li2 = new Livre("comment je vois le monde", "Albert Einstein", 200, 100);

        Etagere e = new Etagere(4);

        e.ajouter(li1);
        e.ajouter(li2);

        System.out.println(e.getLivre(1));
        System.out.println(e.getLivre(2));
    }
}
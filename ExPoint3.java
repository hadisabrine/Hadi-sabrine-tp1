public class ExPoint3 {

    public static void main(String[] args) {

        Point3 p = new Point3("X", 5);

        p.affiche();

        p.translate(2);

        p.affiche();
    }
}
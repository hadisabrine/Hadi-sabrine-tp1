public class Point3 {

    String nom;
    double abscisse;

    
    public Point3(String n, double a) {
        nom = n;
        abscisse = a;
    }

    void affiche() {
        System.out.println("Point " + nom + " : " + abscisse);
    }

    void translate(double valeur) {
        abscisse = abscisse + valeur;
    }
}
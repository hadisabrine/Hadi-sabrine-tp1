public class Point {

    char nom;
    double abscisse;

    
    void initialiser(char n, double a) {
        nom = n;
        abscisse = a;
    }

  
    void initialiser(Point p) {
        nom = p.nom;
        abscisse = p.abscisse;
    }

 
    void affiche() {
        System.out.println("Point " + nom + " : " + abscisse);
    }

   
    void translate(double valeur) {
        abscisse = abscisse + valeur;
    }
}
public class Personne {

    String cin;
    String nom;
    String prenom;
    String email;
    int age;

    void initialiser(String c, String nom, String prenom, String email, int a) {
        cin = c;
        nom = n;
        prenom = p;
        email = e;
        age = a;
    }
    
    void afficherPersonne() {
        System.out.println("CIN : " + cin);
        System.out.println("Nom : " + nom);
        System.out.println("Prenom : " + prenom);
        System.out.println("Email : " + email);
        System.out.println("Age : " + age);
    }
}
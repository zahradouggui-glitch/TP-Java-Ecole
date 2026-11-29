package ecole;

public class Enseignant extends Personne {
 private int  nbHeures;
 private String specialite;
//Constructeur
 public Enseignant(String nom, String prenom, String email,
         String specialite, int nbHeures) {super(nom, prenom, email);

         this.specialite = specialite;
         this.nbHeures = nbHeures;
     }
 @Override
 public String getRole() {
     return "Enseignant";}
 @Override
 public void afficherInfos() {
     super.afficherInfos();

  System.out.println("Specialite : " + specialite);
  System.out.println("Nombre d'heures : " + nbHeures);
 }

}

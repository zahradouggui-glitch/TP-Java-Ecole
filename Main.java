package ecole;

public class Main {
	 public static void main(String[] args) {
// Création de deux étudiants
	Etudiant e1 = new Etudiant(
  "Ali", "Ben Salah", "ali@gmail.com", "E001"
);
	  Etudiant e2 = new Etudiant(
	            "Sara", "Ahmed", "sara@gmail.com", "E002"
	        );
// Création de deux enseignants
	  Enseignant p1 = new Enseignant(
"Karim", "Mansour", "karim@gmail.com","Informatique", 20);

Enseignant p2 = new Enseignant(
"Amira", "Trabelsi", "amira@gmail.com",
"Math", 15); 
// Ajouter les notes
e1.ajouterNote(15);
e1.ajouterNote(17);
e2.ajouterNote(12);
e2.ajouterNote(16);
//Tableau Personne
Personne[] personnes = {e1, e2, p1, p2};

//Afficher les informations
for (Personne p : personnes) {

    System.out.println("------------------");

    p.afficherInfos();
}
}

	 
	 
	 
}


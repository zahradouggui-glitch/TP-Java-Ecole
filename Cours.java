
package ecole;

public class Cours {

    private String intitule;
    private Enseignant enseignantResponsable;
    private Etudiant[] etudiants;
    private int nbEtudiants;

    // Constructeur
    public Cours(String intitule, Enseignant enseignantResponsable) {

        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;
        this.etudiants = new Etudiant[10];
        this.nbEtudiants = 0;
    }

    // Ajouter un étudiant
    public void ajouterEtudiant(Etudiant e) {

        if (nbEtudiants < etudiants.length) {
            etudiants[nbEtudiants] = e;
            nbEtudiants = nbEtudiants + 1;
        }
    }

    // Afficher les informations du cours
    public void afficherCours() {

        System.out.println("Intitule : " + intitule);

        System.out.println("Enseignant responsable :");
        enseignantResponsable.afficherInfos();

        System.out.println("Nombre d'etudiants : " + nbEtudiants);
    }

    // Afficher le meilleur étudiant
    public void afficherMeilleurEtudiant() {

        if (nbEtudiants == 0) {
            System.out.println("Aucun etudiant inscrit");
            return;
        }

        Etudiant meilleur = etudiants[0];

        for (int i = 1; i < nbEtudiants; i++) {

            if (etudiants[i].calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = etudiants[i];
            }
        }

        System.out.println("Meilleur etudiant :");
        meilleur.afficherInfos();

        System.out.println("Moyenne : " + meilleur.calculerMoyenne());
    }
}

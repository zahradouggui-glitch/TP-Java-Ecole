
package ecole;

public class Etudiant extends Personne {

    private String matricule;
    private double[] notes;
    private int nbnotes;

    // Constructeur
    public Etudiant(String nom, String prenom, String email, String matricule) {

        super(nom, prenom, email);

        this.matricule = matricule;
        this.notes = new double[10];
        this.nbnotes = 0;
    }

    // Getter matricule
    public String getMatricule() {
        return matricule;
    }

    // Ajouter une note
    public void ajouterNote(double note) {

        if (nbnotes < notes.length) {
            notes[nbnotes] = note;
            nbnotes = nbnotes + 1;
        }
    }

    // Calculer la moyenne
    public double calculerMoyenne() {

        if (nbnotes == 0) {
            return 0;
        }

        double somme = 0;

        for (int i = 0; i < nbnotes; i++) {
            somme = somme + notes[i];
        }

        return somme / nbnotes;
    }

    @Override
    public String getRole() {
        return "Etudiant";
    }

    // Afficher les informations
    @Override
    public void afficherInfos() {

        super.afficherInfos();

        System.out.println("Matricule : " + matricule);
        System.out.println("Moyenne : " + calculerMoyenne());
    }
}

package tp4;

public class main {

	static class Etudiant1 {
        private static int compteur = 0;
        private final int id;
        private String nom;
        private String prenom;
        private double[] notes;
        private int nbNotes;
        private Filiere filiere;

        public Etudiant1(String nom, String prenom) {
            this.id = ++compteur;
            this.nom = nom;
            this.prenom = prenom;
            this.notes = new double[5];
            this.nbNotes = 0;
        }

        public void ajouterNote(double note) {
            if (nbNotes == notes.length) {
                double[] tmp = new double[notes.length * 2];
                System.arraycopy(notes, 0, tmp, 0, notes.length);
                notes = tmp;
            }
            notes[nbNotes++] = note;
        }

        public double calculerMoyenne() {
            if (nbNotes == 0) return 0.0;
            double somme = 0;
            for (int i = 0; i < nbNotes; i++) somme += notes[i];
            return somme / nbNotes;
        }

        public void afficherNotes() {
            System.out.print("Notes de " + nom + " " + prenom + " : ");
            for (int i = 0; i < nbNotes; i++) {
                System.out.print(notes[i]);
                if (i < nbNotes - 1) System.out.print(", ");
            }
            System.out.println();
        }

        public void setFiliere(Filiere f) { this.filiere = f; }
        public Filiere getFiliere() { return filiere; }
        public int getId() { return id; }
        public String getNom() { return nom; }
        public String getPrenom() { return prenom; }

        @Override
        public String toString() {
            String fil = (filiere != null) ? filiere.getNom() : "Aucune";
            return "Etudiant1[id=" + id +
                   ", nom=" + nom +
                   ", prenom=" + prenom +
                   ", moyenne=" + String.format("%.2f", calculerMoyenne()) +
                   ", filiere=" + fil +
                   "]";
        }
    }

   
    static class Filiere {
        private static int compteur = 0;
        private final int id;
        private String nom;
        private Etudiant1[] etudiants;
        private int nbEtudiants;

        public Filiere(String nom) {
            this.id = ++compteur;
            this.nom = nom;
            this.etudiants = new Etudiant1[5];
            this.nbEtudiants = 0;
        }

        public void ajouterEtudiant(Etudiant1 e) {
            if (nbEtudiants == etudiants.length) {
                Etudiant1[] tmp = new Etudiant1[etudiants.length * 2];
                System.arraycopy(etudiants, 0, tmp, 0, etudiants.length);
                etudiants = tmp;
            }
            etudiants[nbEtudiants++] = e;
            e.setFiliere(this);
        }

        public void afficherEtudiants() {
            System.out.println("Filière " + nom + " (id=" + id + ") → " + nbEtudiants + " étudiants :");
            for (int i = 0; i < nbEtudiants; i++) {
                System.out.println("  • " + etudiants[i].getNom() + " " + etudiants[i].getPrenom() +
                                   " (id=" + etudiants[i].getId() + ")");
            }
        }

        public String getNom() { return nom; }

        @Override
        public String toString() {
            return "Filiere[id=" + id + ", nom=" + nom + ", nbEtudiants=" + nbEtudiants + "]";
        }
    }

   
    public static void main(String[] args) {

        Filiere info   = new Filiere("Informatique");
        Filiere genie  = new Filiere("Génie Civil");

      
        Etudiant1 e1 = new Etudiant1("El Idrissi", "Mohamed");
        Etudiant1 e2 = new Etudiant1("Bentaleb", "Fatima");
        Etudiant1 e3 = new Etudiant1("Chouaib", "Youssef");
        Etudiant1 e4 = new Etudiant1("Lahlou", "Salma");
        Etudiant1 e5 = new Etudiant1("Roussafi", "Hassan");
        Etudiant1 e6 = new Etudiant1("Amrani", "Aïcha");

        
        e1.ajouterNote(14.5); e1.ajouterNote(12.0);
        e2.ajouterNote(15.0); e2.ajouterNote(13.0);
        e3.ajouterNote(16.0); e3.ajouterNote(14.0);
        e4.ajouterNote(11.5); e4.ajouterNote(13.5);
        e5.ajouterNote(12.0); e5.ajouterNote(14.0);
        e6.ajouterNote(10.0); e6.ajouterNote(15.0);

       
        info.ajouterEtudiant(e1);
        info.ajouterEtudiant(e2);
        info.ajouterEtudiant(e3);
        info.ajouterEtudiant(e4);
        info.ajouterEtudiant(e5);
        info.ajouterEtudiant(e6); 

        genie.ajouterEtudiant(new Etudiant1("Belkahia", "Khadija"));
        genie.ajouterEtudiant(new Etudiant1("Laaroussi", "Walid"));

       
        System.out.println(info);
        info.afficherEtudiants();
        System.out.println();

        System.out.println(genie);
        genie.afficherEtudiants();
        System.out.println();

        
        System.out.println("Détail de e3 : " + e3);
    }
}



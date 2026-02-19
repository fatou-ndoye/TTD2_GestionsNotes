package sn.fatoundoye.l2gl.app;

import sn.fatoundoye.l2gl.app.model.Etudiant;
import sn.fatoundoye.l2gl.app.model.Module;
import sn.fatoundoye.l2gl.app.model.Note;

public class Main {
    public static void main(String[] args) {
        System.out.println("TD2 OK - Java fonctionne");
        
        Etudiant etudiant1 = new Etudiant("2026-001", "Awa Ndiaye");
        Etudiant etudiant2 = new Etudiant("2026-002", "Fatou Ndoye");
        
        Module moduleJava = new Module("JAVA", "Programmation Java", 2.0);
        Module moduleBD = new Module("BD", "Bases de données");
        
        Note note1 = new Note(etudiant1, moduleJava, 17.5);
        Note note2 = new Note(etudiant2, moduleBD, 15.0);
        
        System.out.println("\n--- Affichage des objets ---");
        System.out.println(etudiant1);
        System.out.println(moduleJava);
        System.out.println(note1);
        
        System.out.println();
        System.out.println(etudiant2);
        System.out.println(moduleBD);
        System.out.println(note2);
        
        System.out.println("\n--- BILAN TD2 ---");
        System.out.println("Etudiants créés: " + Etudiant.getCompteur());
        System.out.println("Dernière note: " + note2.getValeur() + "/20");
        System.out.println("Points (coeff): " + note2.points());
    }
}
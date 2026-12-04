package main;

import entities.Departement;
import entities.Employe;
import services.AffectationHashMap;
import services.DepartementHashSet;
import services.SocieteArrayList;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(3, "Ben Ali", "Ahmed", "Informatique", 2);
        Employe e2 = new Employe(1, "Trabelsi", "Sarra", "RH", 3);
        Employe e3 = new Employe(5, "Gharbi", "Mohamed", "Informatique", 1);
        Employe e4 = new Employe(2, "Mansour", "Ines", "Finance", 2);
        Employe e5 = new Employe(4, "Amri", "Youssef", "Informatique", 2);

        // Ajout
        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);
        societe.ajouterEmploye(e4);
        societe.ajouterEmploye(e5);

        System.out.println("===== Liste des employés =====");
        societe.displayEmploye();

        // Recherche
        System.out.println("\n===== Recherche =====");
        System.out.println("Recherche par nom 'Gharbi' : " + societe.rechercherEmploye("Gharbi"));
        System.out.println("Recherche de e4 : " + societe.rechercherEmploye(e4));

        // Tri naturel (Comparable) : par id
        System.out.println("\n===== Tri par id (Comparable) =====");
        societe.trierEmployeParId();
        societe.displayEmploye();

        // Tri personnalisé (Comparator) : département, puis grade, puis nom
        System.out.println("\n===== Tri par département, grade, nom (Comparator) =====");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();

        // IRechercheAvancee
        System.out.println("\n===== Employés du département Informatique =====");
        List<Employe> info = societe.rechercherParDepartement("Informatique");
        for (Employe e : info) {
            System.out.println(e);
        }

        // Suppression
        System.out.println("\n===== Suppression de e2 =====");
        societe.supprimerEmploye(e2);
        societe.displayEmploye();
        System.out.println("e2 existe encore ? " + societe.rechercherEmploye(e2));

        // ===================== PROSIT 9 : Gestion des départements =====================

        System.out.println("\n===== PROSIT 9 : DÉPARTEMENTS =====");

        DepartementHashSet gestionDep = new DepartementHashSet();

        Departement d1 = new Departement(3, "Informatique", 25);
        Departement d2 = new Departement(1, "RH", 8);
        Departement d3 = new Departement(4, "Finance", 12);
        Departement d4 = new Departement(2, "Marketing", 12);
        Departement d5 = new Departement(5, "Finance", 5);

        gestionDep.ajouterDepartement(d1);
        gestionDep.ajouterDepartement(d2);
        gestionDep.ajouterDepartement(d3);
        gestionDep.ajouterDepartement(d4);
        gestionDep.ajouterDepartement(d5);
        gestionDep.ajouterDepartement(new Departement(1, "RH", 8)); // doublon refusé par le HashSet

        System.out.println("\n--- Liste des départements (HashSet, sans ordre) ---");
        gestionDep.afficherDepartements();

        System.out.println("\n--- Recherche ---");
        System.out.println("Recherche 'Finance' : " + gestionDep.rechercherDepartement("Finance"));
        System.out.println("Recherche 'Logistique' : " + gestionDep.rechercherDepartement("Logistique"));
        System.out.println("Recherche de d4 : " + gestionDep.rechercherDepartement(d4));

        System.out.println("\n--- Tri par id ---");
        gestionDep.trierDepartementsParId();

        System.out.println("\n--- Tri par nom puis nombre d'employés ---");
        gestionDep.trierDepartementsParNomEtNombreEmployes();

        System.out.println("\n--- Suppression de d2 (RH) ---");
        gestionDep.supprimerDepartement(d2);
        gestionDep.afficherDepartements();
        System.out.println("d2 existe encore ? " + gestionDep.rechercherDepartement(d2));

        // ===================== PROSIT 10 : Affectations Employé -> Département =====================

        System.out.println("\n===== PROSIT 10 : AFFECTATIONS =====");

        AffectationHashMap affectation = new AffectationHashMap();

        // 3.b Insertion de plusieurs couples Employe - Departement
        affectation.ajouterEmployeDepartement(e1, d1); // Ben Ali  -> Informatique
        affectation.ajouterEmployeDepartement(e2, d2); // Trabelsi -> RH
        affectation.ajouterEmployeDepartement(e3, d1); // Gharbi   -> Informatique
        affectation.ajouterEmployeDepartement(e4, d3); // Mansour  -> Finance
        affectation.ajouterEmployeDepartement(e5, d4); // Amri     -> Marketing

        System.out.println("\n--- Employés et départements ---");
        affectation.afficherEmployesEtDepartements();

        // 3.c Même employé dans deux départements différents
        System.out.println("\n--- Ajout de Ben Ali (e1) dans un 2e département (Finance) ---");
        affectation.ajouterEmployeDepartement(e1, d3);
        affectation.afficherEmployesEtDepartements();
        // Constat : la clé (employé) est unique dans une Map. Le 2e put() ne crée pas
        // de doublon : il REMPLACE l'ancien département par le nouveau.

        // 6. Liste des employés
        System.out.println("\n--- Liste des employés ---");
        affectation.afficherEmployes();

        // 7. Liste des départements
        System.out.println("\n--- Liste des départements ---");
        affectation.afficherDepartements();

        // 8. et 9. Recherches
        System.out.println("\n--- Recherches ---");
        System.out.println("Employé e3 existe ? " + affectation.rechercherEmploye(e3));
        System.out.println("Département Marketing (d4) existe ? " + affectation.rechercherDepartement(d4));
        System.out.println("Département RH (d2) existe ? " + affectation.rechercherDepartement(d2));

        // 10. Tri par id avec TreeMap
        System.out.println("\n--- Tri par id (TreeMap) ---");
        TreeMap<Employe, Departement> triee = affectation.trierMap();
        for (Map.Entry<Employe, Departement> entry : triee.entrySet()) {
            System.out.println(entry.getKey() + "  -->  " + entry.getValue());
        }

        // 5. Suppression d'une affectation précise
        System.out.println("\n--- Suppression de l'affectation (e5, Informatique) : n'existe pas ---");
        affectation.supprimerEmployeEtDepartement(e5, d1);
        System.out.println("e5 existe encore ? " + affectation.rechercherEmploye(e5));

        System.out.println("\n--- Suppression de l'affectation (e5, Marketing) : existe ---");
        affectation.supprimerEmployeEtDepartement(e5, d4);
        System.out.println("e5 existe encore ? " + affectation.rechercherEmploye(e5));

        // 4. Suppression d'un employé
        System.out.println("\n--- Suppression de l'employé e2 ---");
        affectation.supprimerEmploye(e2);
        affectation.afficherEmployesEtDepartements();
    }
}

package services;

import entities.Departement;
import entities.Employe;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

// 1. Collection clé-valeur : clé = Employe, valeur = Departement
//    Une clé est unique dans une Map -> un employé n'a qu'un seul département.
//    HashMap : les éléments ne sont pas triés.
public class AffectationHashMap {

    private Map<Employe, Departement> affectations = new HashMap<>();

    // 2. Affectation d'un employé à un département
    public void ajouterEmployeDepartement(Employe e, Departement d) {
        Departement ancien = affectations.put(e, d);
        if (ancien != null && !ancien.equals(d)) {
            // La clé existe déjà : put() remplace l'ancien département
            System.out.println("L'employé " + e.getNom() + " était affecté à " + ancien.getNomDepartement()
                    + " -> réaffecté à " + d.getNomDepartement());
        }
    }

    // 3.a Affichage des employés et de leurs départements
    public void afficherEmployesEtDepartements() {
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(entry.getKey() + "  -->  " + entry.getValue());
        }
    }

    // 4. Suppression d'un employé
    public void supprimerEmploye(Employe e) {
        affectations.remove(e);
    }

    // 5. Suppression d'une affectation précise (seulement si e est affecté à d)
    public void supprimerEmployeEtDepartement(Employe e, Departement d) {
        affectations.remove(e, d);
    }

    // 6. Affichage des employés
    public void afficherEmployes() {
        for (Employe e : affectations.keySet()) {
            System.out.println(e);
        }
    }

    // 7. Affichage des départements
    public void afficherDepartements() {
        for (Departement d : affectations.values()) {
            System.out.println(d);
        }
    }

    // 8. Recherche d'un employé (clé)
    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }

    // 9. Recherche d'un département (valeur)
    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }

    // 10. Tri des employés par id : TreeMap utilise compareTo() de Employe (Comparable, par id)
    public TreeMap<Employe, Departement> trierMap() {
        return new TreeMap<>(affectations);
    }
}

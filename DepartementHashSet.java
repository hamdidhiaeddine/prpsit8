package services;

import entities.Departement;
import interfaces.IDepartement;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class DepartementHashSet implements IDepartement<Departement> {

    private Set<Departement> departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement d) {
        // add() renvoie false si le département existe déjà (même id et même nom)
        if (!departements.add(d)) {
            System.out.println("Département déjà existant : " + d.getNomDepartement());
        }
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    @Override
    public void supprimerDepartement(Departement d) {
        departements.remove(d);
    }

    @Override
    public void afficherDepartements() {
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    // Un HashSet n'a pas d'ordre : on trie dans un TreeSet (tri naturel = Comparable, par id)
    @Override
    public void trierDepartementsParId() {
        TreeSet<Departement> tries = new TreeSet<>(departements);
        for (Departement d : tries) {
            System.out.println(d);
        }
    }

    // Tri personnalisé (Comparator) : par nom, puis par nombre d'employés
    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        TreeSet<Departement> tries = new TreeSet<>(
                Comparator.comparing(Departement::getNomDepartement, String.CASE_INSENSITIVE_ORDER)
                        .thenComparingInt(Departement::getNombreEmployes)
                        .thenComparingInt(Departement::getId)
        );
        tries.addAll(departements);
        for (Departement d : tries) {
            System.out.println(d);
        }
    }
}

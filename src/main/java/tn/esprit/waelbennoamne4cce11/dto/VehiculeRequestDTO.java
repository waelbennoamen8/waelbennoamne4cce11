
package tn.esprit.waelbennoamne4cce11.dto;

import tn.esprit.waelbennoamne4cce11.domaine.CategorieVehicule;

import java.math.BigDecimal;

public record VehiculeRequestDTO(
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        Long agenceId
) {
}

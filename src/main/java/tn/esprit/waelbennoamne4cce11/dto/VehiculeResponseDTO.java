
package tn.esprit.waelbennoamne4cce11.dto;

import tn.esprit.waelbennoamne4cce11.domaine.CategorieVehicule;
import tn.esprit.waelbennoamne4cce11.domaine.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String agenceNom,
        List<String> equipements
) {
}

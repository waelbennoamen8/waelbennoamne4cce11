
package tn.esprit.waelbennoamne4cce11.domaine;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence;

    private String nom;

    private String ville;

    private String adresse;

    private String telephone;

    // Une agence possède plusieurs employés
    @OneToMany(
            mappedBy = "agence",
            fetch = FetchType.LAZY
    )
    @JsonManagedReference("agence-employes")
    private List<Employe> employes = new ArrayList<>();

    // Une agence possède plusieurs véhicules
    @OneToMany(
            mappedBy = "agence",
            fetch = FetchType.LAZY
    )
    @JsonManagedReference("agence-vehicules")
    private List<Vehicule> vehicules = new ArrayList<>();
}


package tn.esprit.waelbennoamne4cce11.domaine;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEquipement;

    @NotBlank(message = "Le libellé de l'équipement est obligatoire")
    private String libelle;

    // Côté inverse de la relation ManyToMany
    @JsonIgnore
    @ManyToMany(
            mappedBy = "equipements",
            fetch = FetchType.LAZY
    )
    private Set<Vehicule> vehicules = new HashSet<>();
}

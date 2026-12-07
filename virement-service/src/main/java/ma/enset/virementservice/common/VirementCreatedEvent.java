package ma.enset.virementservice.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.virementservice.enums.StatutVirement;
import ma.enset.virementservice.enums.TypeVirement;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VirementCreatedEvent {
    private String id;
    private String beneficiaireId;
    private String ribSource;
    private double montant;
    private String description;
    private LocalDateTime date;
    private TypeVirement type;
    private StatutVirement statut;
}

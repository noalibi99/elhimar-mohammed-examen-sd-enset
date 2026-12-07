package ma.enset.virementservice.query.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.virementservice.enums.StatutVirement;
import ma.enset.virementservice.enums.TypeVirement;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Virement {
    @Id
    private String id;
    private String beneficiaireId;
    private String ribSource;
    private double montant;
    private String description;
    private LocalDateTime date;
    @Enumerated(EnumType.STRING)
    private TypeVirement type;
    @Enumerated(EnumType.STRING)
    private StatutVirement statut;
}

package ma.enset.virementservice.mcp;

import lombok.RequiredArgsConstructor;
import ma.enset.virementservice.common.GetAllVirementsQuery;
import ma.enset.virementservice.common.GetVirementByIdQuery;
import ma.enset.virementservice.common.GetVirementsByBeneficiaireQuery;
import ma.enset.virementservice.query.entity.Virement;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VirementMcpTools {

    private final QueryGateway queryGateway;

    @Tool(description = "Retourne la liste de tous les virements bancaires avec leur montant, type et statut")
    public List<Virement> getAllVirements() {
        return queryGateway.query(
                new GetAllVirementsQuery(),
                ResponseTypes.multipleInstancesOf(Virement.class)
        ).join();
    }

    @Tool(description = "Retourne les détails d'un virement à partir de son identifiant (id)")
    public Virement getVirementById(String id) {
        return queryGateway.query(
                new GetVirementByIdQuery(id),
                ResponseTypes.instanceOf(Virement.class)
        ).join();
    }

    @Tool(description = "Retourne la liste des virements associés à un bénéficiaire donné via son beneficiaireId")
    public List<Virement> getVirementsByBeneficiaire(String beneficiaireId) {
        return queryGateway.query(
                new GetVirementsByBeneficiaireQuery(beneficiaireId),
                ResponseTypes.multipleInstancesOf(Virement.class)
        ).join();
    }
}

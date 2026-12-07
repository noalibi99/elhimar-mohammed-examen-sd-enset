package ma.enset.beneficiaireservice.mcp;

import lombok.RequiredArgsConstructor;
import ma.enset.beneficiaireservice.common.GetAllBeneficiairesQuery;
import ma.enset.beneficiaireservice.common.GetBeneficiaireByIdQuery;
import ma.enset.beneficiaireservice.query.entity.Beneficiaire;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaireMcpTools {

    private final QueryGateway queryGateway;

    @Tool(description = "Retourne la liste de tous les bénéficiaires enregistrés dans la banque")
    public List<Beneficiaire> getAllBeneficiaires() {
        return queryGateway.query(
                new GetAllBeneficiairesQuery(),
                ResponseTypes.multipleInstancesOf(Beneficiaire.class)
        ).join();
    }

    @Tool(description = "Retourne les détails d'un bénéficiaire à partir de son identifiant (id)")
    public Beneficiaire getBeneficiaireById(String id) {
        return queryGateway.query(
                new GetBeneficiaireByIdQuery(id),
                ResponseTypes.instanceOf(Beneficiaire.class)
        ).join();
    }
}

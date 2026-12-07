package ma.enset.beneficiaireservice.command.controller;

import lombok.RequiredArgsConstructor;
import ma.enset.beneficiaireservice.common.CreateBeneficiaireCommand;
import ma.enset.beneficiaireservice.common.CreateBeneficiaireRequest;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/beneficiaires/commands")
@RequiredArgsConstructor
public class BeneficiaireCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public Map<String, String> createBeneficiaire(@RequestBody CreateBeneficiaireRequest request) {
        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateBeneficiaireCommand(
                id,
                request.getNom(),
                request.getPrenom(),
                request.getRib(),
                request.getType()
        ));
        return Map.of(
                "id", id,
                "message", "Bénéficiaire créé avec succès"
        );
    }

    @GetMapping("/events/{id}")
    public List<Map<String, Object>> getEvents(@PathVariable String id) {
        return eventStore.readEvents(id).asStream()
                .map(event -> Map.<String, Object>of(
                        "eventId", event.getIdentifier(),
                        "type", event.getPayloadType().getSimpleName(),
                        "sequenceNumber", event.getSequenceNumber(),
                        "timestamp", event.getTimestamp().toString(),
                        "payload", event.getPayload()
                ))
                .toList();
    }
}

package ma.enset.virementservice.command.controller;

import lombok.RequiredArgsConstructor;
import ma.enset.virementservice.common.CreateVirementCommand;
import ma.enset.virementservice.common.CreateVirementRequest;
import ma.enset.virementservice.common.UpdateStatusRequest;
import ma.enset.virementservice.common.UpdateVirementStatusCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/virements/commands")
@RequiredArgsConstructor
public class VirementCommandController {

    private final CommandGateway commandGateway;
    private final EventStore eventStore;

    @PostMapping("/create")
    public Map<String, String> createVirement(@RequestBody CreateVirementRequest request) {
        String id = UUID.randomUUID().toString();
        commandGateway.sendAndWait(new CreateVirementCommand(
                id,
                request.getBeneficiaireId(),
                request.getRibSource(),
                request.getMontant(),
                request.getDescription(),
                request.getType()
        ));
        return Map.of(
                "id", id,
                "statut", "PENDING",
                "message", "Virement créé avec succès"
        );
    }

    @PutMapping("/{id}/status")
    public Map<String, Object> updateStatus(@PathVariable String id, @RequestBody UpdateStatusRequest request) {
        commandGateway.sendAndWait(new UpdateVirementStatusCommand(id, request.getStatut()));
        return Map.of(
                "id", id,
                "statut", request.getStatut(),
                "message", "Statut du virement mis à jour"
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

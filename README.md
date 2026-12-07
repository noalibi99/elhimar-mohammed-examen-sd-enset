# Examen Systèmes Distribués Agentiques — ENSET

POC bancaire basé sur une architecture micro-services (**CQRS**, **Event Sourcing**, **Axon Framework**, **Spring Boot**, **Spring Cloud** et **Spring AI MCP**).

## Infrastructure (Axon Server)

```bash
docker compose up -d
```

- Axon Server UI : `http://localhost:8024` (gRPC : `localhost:8124`)

---

## Étape 2 — Architecture Technique et Diagramme de Classes

L'architecture repose sur des micro-services CQRS/Event Sourcing connectés à Axon Server et H2, exposés derrière une passerelle API et interrogés par un assistant IA via MCP. Le diagramme de classes modélise les deux entités principales (`Beneficiaire` et `Virement`) avec leurs énumérations et méthodes métier.

![Architecture et Diagramme de Classes](docs/screenshots/step2-diagrams.png)

---

## Étape 3 — Service Bénéficiaires (`beneficiaire-service` : `8081`)

### Documentation Swagger UI
Interface OpenAPI exposant les endpoints de commande (écriture) et de requête (lecture) du service des bénéficiaires.

![Swagger UI Beneficiaire](docs/screenshots/step3-swagger-overview.png)

### Création d'un bénéficiaire (RIB valide)
La commande `CreateBeneficiaireCommand` valide le format du RIB (24 chiffres) et enregistre l'événement `BeneficiaireCreatedEvent` dans Axon Server.

![Creation beneficiaire valide](docs/screenshots/step3-swagger-create-valid.png)

### Validation métier du RIB (RIB invalide)
Si le RIB ne respecte pas les 24 chiffres ou échoue à la simulation de validation REST, l'agrégat rejette la commande et retourne une erreur HTTP `400`.

![Validation RIB invalide](docs/screenshots/step3-swagger-create-invalid-rib.png)

### Consultation des bénéficiaires (Query Side)
La partie lecture interroge la projection H2 via le `QueryGateway` d'Axon pour retourner la liste des bénéficiaires enregistrés.

![Liste des beneficiaires](docs/screenshots/step3-swagger-queries.png)

### Base de données H2 (`BENEFICIAIRE`)
Les événements consommés mettent à jour la table `BENEFICIAIRE` dans H2 pour assurer des lectures rapides côté Query.

![Table H2 Beneficiaire](docs/screenshots/step3-h2-beneficiaire.png)

### Axon Server (Event Store & Message Broker)
Axon Server centralise l'enregistrement du micro-service `beneficiaire-service` ainsi que le stockage et le routage des événements.

![Axon Server Overview](docs/screenshots/step3-axon-server.png)

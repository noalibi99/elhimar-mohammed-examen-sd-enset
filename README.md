# Examen Systèmes Distribués Agentiques — ENSET

POC bancaire basé sur une architecture micro-services (**CQRS**, **Event Sourcing**, **Axon Framework**, **Spring Boot**, **Spring Cloud** et **Spring AI MCP**).

## Modules actifs

| Module | Description | Port |
|---|---|---|
| `beneficiaire-service` | Gestion des bénéficiaires (CQRS/ES) | `8081` |


## Infrastructure (Axon Server)

- UI Web : `http://localhost:8024`
- gRPC : `localhost:8124`

Lancer Axon Server :

```bash
docker compose up -d
```

Compiler le projet :

```bash
mvn clean compile
```

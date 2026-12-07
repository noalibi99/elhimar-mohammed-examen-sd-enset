# Architecture Technique et Diagramme de Classes Global

## 1. Architecture Technique

L'application repose sur une architecture micro-services utilisant **CQRS / Event Sourcing** (Axon Framework + Axon Server) pour la gestion des bénéficiaires et des virements, avec un assistant IA connecté en **MCP** et des services techniques Spring Cloud.

```mermaid
flowchart LR
    Client["Client Web / Swagger"] --> GW["API Gateway (:8080)"]
    GW --> BEN["Beneficiaire Service (:8081)"]
    GW --> VIR["Virement Service (:8082)"]
    GW --> BOT["Chat-Bot Service (:8083)"]

    BOT -- "MCP" --> BEN
    BOT -- "MCP" --> VIR

    BEN --> AXON[("Axon Server<br/>Event Store (:8124)")]
    VIR --> AXON
    BEN --> H2B[("H2 DB")]
    VIR --> H2V[("H2 DB")]

    EUR["Eureka Server (:8761)"] -.-> GW
    CFG["Config Server (:8888)"] -.-> GW
```

---

## 2. Diagramme de Classes Global

Ce diagramme représente les entités métier principales (`Beneficiaire` et `Virement`), leurs énumérations ainsi que les règles de validation associées.

```mermaid
classDiagram
    class TypeBeneficiaire {
        <<enumeration>>
        PHYSIQUE
        MORALE
    }

    class Beneficiaire {
        -String id
        -String nom
        -String prenom
        -String rib
        -TypeBeneficiaire type
        +validerRib() boolean
    }

    class TypeVirement {
        <<enumeration>>
        NORMAL
        INSTANTANE
    }

    class StatutVirement {
        <<enumeration>>
        PENDING
        EXECUTED
        REJECTED
        CANCELED
    }

    class Virement {
        -String id
        -String beneficiaireId
        -String ribSource
        -double montant
        -String description
        -LocalDateTime date
        -TypeVirement type
        -StatutVirement statut
        +verifierSolde() boolean
        +changerStatut(StatutVirement) void
    }

    Beneficiaire --> TypeBeneficiaire
    Virement --> TypeVirement
    Virement --> StatutVirement
    Beneficiaire "1" <-- "0..*" Virement : beneficiaireId
```

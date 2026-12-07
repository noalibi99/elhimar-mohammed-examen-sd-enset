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

---

## Étape 4 — Service Virements (`virement-service` : `8082`)

### Création d'un virement (règles métier valides)
La commande `CreateVirementCommand` vérifie que le montant est supérieur à 100 DH et que le solde simulé est suffisant, puis initialise le virement à l'état `PENDING`.

![Creation virement valide](docs/screenshots/step4-swagger-create-valid.png)

### Contrôle du montant et du solde
Si le montant est inférieur ou égal à 100 DH (ou si le solde est insuffisant), l'agrégat rejette la commande et retourne une erreur HTTP `400`.

![Validation regle montant virement](docs/screenshots/step4-swagger-rules-error.png)

### Transition d'état autorisée (`PENDING` → `EXECUTED`)
L'endpoint de mise à jour du statut permet de faire évoluer un virement `PENDING` vers `EXECUTED`, `REJECTED` ou `CANCELED`, tout en bloquant toute transition depuis un état terminal.

![Mise a jour statut virement](docs/screenshots/step4-swagger-status-transition.png)

### Base de données H2 (`VIREMENT`)
La table `VIREMENT` dans H2 conserve l'état projeté de chaque virement après exécution des événements `VirementCreatedEvent` et `VirementStatusUpdatedEvent`.

![Table H2 Virement](docs/screenshots/step4-h2-virement.png)

---

## Étape 5 — Assistant Conversationnel (`chat-bot-service` : `8083` + MCP)

Les micro-services `beneficiaire-service` et `virement-service` exposent leurs outils de lecture via **MCP (Model Context Protocol)** en SSE, et `chat-bot-service` (Spring AI + DeepSeek, clé configurée via `.env`) interroge ces outils en langage naturel.

![Chatbot MCP Swagger UI](docs/screenshots/step5-chatbot-beneficiaires.png)

---

## Étape 6 — Services Techniques (`discovery-service`, `config-service`, `gateway-service`)

- **`discovery-service` (`8761`)** : serveur Eureka assurant l'enregistrement et la découverte des micro-services (`BENEFICIAIRE-SERVICE`, `VIREMENT-SERVICE`, `CHAT-BOT-SERVICE`, `GATEWAY-SERVICE`).
- **`config-service` (`8888`)** : serveur de configuration centralisée en mode `native` (`config-repo/*.properties`).
- **`gateway-service` (`8080`)** : passerelle API réactive (Spring Cloud Gateway) routant `/api/beneficiaires/**`, `/api/virements/**` et `/api/chat/**` via Eureka (`lb://...`).

![Eureka Dashboard](docs/screenshots/step6-eureka-dashboard.png)

### Axon Server (Vue finale)
Axon Server centralise les deux micro-services métier (`beneficiaire-service` et `virement-service`) ainsi que le stockage de leurs événements dans le contexte `default`.

![Axon Server Final](docs/screenshots/step6-axon-server-final.png)

---

## Étape 7 — Interface Web Angular (`frontend` : `4200`)

Interface Angular minimale (composants standalone) connectée à `gateway-service` (`http://localhost:8080/api`) avec trois onglets : **Bénéficiaires** (création avec validation RIB et liste), **Virements** (création et transitions de statut) et **Assistant IA** (chatbot MCP + DeepSeek).

```bash
cd frontend
npm install
npm start
```

### Gestion des Bénéficiaires (Angular)
Formulaire de création avec contrôle du RIB et tableau des bénéficiaires enregistrés.

![Angular Beneficiaires](docs/screenshots/step7-angular-beneficiaires.png)

### Gestion des Virements et Transitions (Angular)
Création de virements et mise à jour directe du statut (`Exécuter`, `Rejeter`, `Annuler`) pour les virements `PENDING`.

![Angular Virements](docs/screenshots/step7-angular-virements.png)

### Assistant Conversationnel IA (Angular)
Interface de chat connectée à `chat-bot-service` via la passerelle API pour interroger les données métier en langage naturel.

![Angular Chatbot](docs/screenshots/step7-angular-chatbot.png)

---

## Étape 8 — Pipeline DevOps (Docker, Docker Compose & Jenkins)

- **Dockerfiles** : chaque micro-service backend (`eclipse-temurin:21-jre-alpine`) et le frontend Angular (`nginx:alpine`) disposent de leur `Dockerfile`.
- **Docker Compose** : [docker-compose.yml](docker-compose.yml) orchestre `axonserver`, `discovery-service`, `config-service`, `beneficiaire-service`, `virement-service`, `chat-bot-service`, `gateway-service` et `frontend`.
- **Jenkinsfile** : pipeline déclaratif en 5 étapes (`Checkout`, `Build & Test Backend`, `Build Frontend`, `Build Docker Images`, `Deploy`) exécutable via Jenkins (`java -jar ~/jenkins/jenkins.war --httpPort=8090`).

### Exécution du Pipeline Jenkins (`examen-sd-enset`)
Vue des étapes du pipeline CI/CD dans Jenkins (`Checkout`, `Build & Test Backend`, `Build Frontend`, `Validate Docker Compose`).

![Jenkins Stage View](docs/screenshots/step8-jenkins-dashboard.png)

### Console Output du Build `#1`
Sortie console confirmant la génération du bundle frontend, la validation Docker Compose et le statut final `SUCCESS`.

![Jenkins Console Output](docs/screenshots/step8-jenkins-pipeline.png)

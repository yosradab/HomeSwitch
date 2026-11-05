# HomeSwitch — API d'échange de logements (Spring Boot)

API REST de **HomeSwitch**, une plateforme d'**échange de maisons entre particuliers** : les membres publient leur logement, cherchent un échange (réciproque, non réciproque ou avec des points d'hôte), envoient des demandes et échangent par chat.

Projet académique réalisé à ESPRIT.

## Fonctionnalités

- **Authentification JWT** : inscription, connexion, rôles (admin, client), mot de passe oublié
- **Annonces de logements** (`/HomeForum`) : description, photos, équipements, localisation, avis
  - recherche par localisation
  - filtres par type d'échange : **réciproque**, **échange libre** (*any exchange*), **points d'hôte** (*guest points*)
- **Logements géolocalisés** (`/homes`) : nom du lieu, latitude, longitude
- **Demandes d'échange** (`/bookings`) : création, acceptation ou refus, modification, suppression, disponibilités
- **Agenda** des événements et réservations (recherche par date ou par nom)
- **Paiement Stripe** (`/stripe`) : création, confirmation et annulation d'un paiement
- **Chat temps réel** avec WebSocket / STOMP (`/notification/message`)
- **E-mails** (`/mail`) via Spring Mail
- Upload de photos de profil et de logement, recherche avancée d'utilisateurs (`/user/recherche-avancee`)
- Documentation **Swagger / OpenAPI**

## Stack technique

| Élément | Technologie |
|---|---|
| Langage | Java 17 |
| Framework | Spring Boot 2.5 (Web, Data JPA, Security, Mail, WebSocket) |
| Sécurité | Spring Security + JWT |
| Base de données | MySQL (H2 pour les tests) |
| Paiement | Stripe Java |
| Documentation | springdoc-openapi |
| Autres | Lombok, iban4j, Apache Commons |

## Architecture

```
src/main/java/com/example/demo/
├── authentication/   # Inscription, connexion, mot de passe oublié
├── configuration/    # Sécurité, JWT, WebSocket, OpenAPI, CORS
├── controllers/      # Endpoints REST
├── entities/         # Home, Forum, Booking, Client, Admin, Calendar, ChatBox…
├── Interfaces/       # Contrats des services
├── Repositories/     # Spring Data JPA
├── services/         # Logique métier (dont PaymentService pour Stripe)
└── utils/            # Pagination, newsletter, listeners WebSocket
```

## Lancer le projet

Prérequis : JDK 17, MySQL.

1. Créer `src/main/resources/application.properties` (non versionné), par exemple :
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/homeswitch?createDatabaseIfNotExist=true
   spring.datasource.username=root
   spring.datasource.password=
   spring.jpa.hibernate.ddl-auto=update
   spring.mail.host=smtp.gmail.com
   spring.mail.port=587
   spring.mail.username=<votre-email>
   spring.mail.password=<mot-de-passe-application>
   stripe.key.secret=<clé-secrète-stripe>
   ```
2. Lancer :
   ```bash
   ./mvnw spring-boot:run
   ```
3. Swagger UI : http://localhost:8080/swagger-ui.html

## Auteur

**Yosra Dab** — Ingénieure logiciel Full Stack · [Portfolio](https://yosradab.vercel.app) · [GitHub](https://github.com/yosradab) · [LinkedIn](https://linkedin.com/in/yosradab)

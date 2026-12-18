# ProxiBanque

API REST de gestion des clients d'une banque : chaque client est suivi par un conseiller, rattaché à un directeur d'agence.

## Technologies

Java 25, Spring Boot 4.2.1 (Web MVC, Data JPA, Validation), H2 en mémoire, MapStruct, Lombok.

## Lancer le projet

Prérequis : JDK 25. Maven est fourni par le wrapper.

```bash
./mvnw spring-boot:run   # http://localhost:8080
./mvnw test
```

La base H2 est en mémoire : elle est vide au démarrage et perdue à l'arrêt.

## API

| Méthode | URL | Succès | Erreurs |
|---|---|---|---|
| `GET` | `/clients` | 200, liste des clients | |
| `POST` | `/clients` | 201, client créé | 422, 404 (conseiller inconnu) |
| `PUT` | `/clients/{id}` | 200, client modifié | 422, 404 (client ou conseiller inconnu) |
| `DELETE` | `/clients/{id}` | 204 | 404 (client inconnu) |

Corps de `POST` et `PUT` (tous les champs sont obligatoires) :

```json
{ "nom": "MVOULA", "prenom": "David", "bankAdvisorId": 1 }
```

Réponse :

```json
{ "id": 1, "nom": "MVOULA", "prenom": "David" }
```

Une erreur 422 renvoie un message par champ invalide, par exemple `{"nom": "must not be blank"}`.

Une erreur 404 précise la ressource introuvable :

```json
{ "status": 404, "error": "Not Found", "message": "Le client avec cet id n'existe pas." }
```

> L'API ne permet pas encore de créer une agence, un directeur ou un conseiller. `POST /clients` répond donc 404 tant qu'aucun conseiller n'a été ajouté en base.

## Architecture

| Package | Rôle |
|---|---|
| `controller` | Points d'entrée REST et gestion des erreurs |
| `service` | Logique métier |
| `repository` | Accès aux données (Spring Data JPA) |
| `mapper` | Conversion entité ↔ DTO (MapStruct) |
| `dto` | Objets échangés par l'API |
| `entity` | Entités JPA |
| `exceptions` | Exceptions de l'application |

## Diagramme UML des entités métiers

```mermaid
classDiagram
    direction TB

    class Person {
        <<abstract>>
        ~String nom
        ~String prenom
    }
    class Agency {
        <<entity>>
        ~Long id
        ~String nom
        ~LocalDateTime created_at
    }
    class AgencyDirector {
        <<entity>>
        ~Long id
    }
    class BankAdvisor {
        <<entity>>
        -Long id
    }
    class Client {
        <<entity>>
        ~Long id
    }

    Person <|-- AgencyDirector
    Person <|-- BankAdvisor
    Person <|-- Client
    AgencyDirector "0..1" --> "1" Agency : agency
    AgencyDirector "1" *-- "0..*" BankAdvisor : director / bankAdvisors
    Client "0..*" --> "1" BankAdvisor : bankAdvisor
```

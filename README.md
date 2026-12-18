# Spring Boot Course

Travaux pratiques du cours Spring Boot (EPITA). Le dépôt contient sept projets Maven indépendants.

## Projets

| Dossier | Description |
|---|---|
| `coffeMachine/` | API REST de gestion de cafés : controller, service, repository JPA (H2), DTO, mapper et validation des entrées. |
| `coffeeMachine7/` | Version enrichie de l'API cafés : pagination, logs par niveau, Actuator, threads virtuels, propriétés de configuration et tests (`@WebMvcTest`, `@DataJpaTest`). |
| `coffee-hexa-sb4-ok/` | API cafés réécrite en **architecture hexagonale** (ports & adapters) : domaine sans Spring, mappers MapStruct, avis (`Review`) et démonstration du problème N+1. |
| `demoExplicite/` | Démo d'injection de dépendances avec une configuration **explicite** (`ReportConfig`). |
| `demoimplicite/` | Même démo avec une configuration **implicite** (détection automatique des composants). |
| `demoaop/` | Démo de programmation orientée aspect : l'aspect `Audience` s'exécute avant chaque `Performance.perform()`. |
| `ProxiBanque_David_MVOULA/` | Projet ProxiBanque : squelette Spring Boot (Web MVC, JPA, H2, validation, MapStruct, Lombok). |

## Prérequis

- Java 25 (requis pour tous les projets)
- Maven (le wrapper `./mvnw` est fourni dans chaque projet)

Spring Boot 4.1.1 pour tous les projets, sauf `ProxiBanque_David_MVOULA` (4.2.1), `demoaop` (4.2.0) et `coffee-hexa-sb4-ok` (4.0.6).

## Lancer un projet

```bash
cd coffeMachine        # ou coffeeMachine7 / coffee-hexa-sb4-ok / demoExplicite / demoimplicite / demoaop / ProxiBanque_David_MVOULA
./mvnw spring-boot:run
```

Lancer les tests :

```bash
./mvnw test
```

## API `coffeMachine`

L'application écoute sur `http://localhost:8080`. Les données sont stockées dans une base H2 en mémoire, initialisée au démarrage avec trois cafés.

| Méthode | URL | Description |
|---|---|---|
| `GET` | `/coffees` | Liste tous les cafés |
| `GET` | `/coffees/{id}` | Retourne un café, ou 404 s'il n'existe pas |
| `POST` | `/coffees` | Crée un café |
| `PATCH` | `/coffees/{id}` | Met à jour le nom et/ou le prix d'un café, ou 404 s'il n'existe pas |

Exemple de création :

```bash
curl -X POST localhost:8080/coffees \
  -H 'Content-Type: application/json' \
  -d '{"name":"Cappuccino","price":50}'
```

Exemple de mise à jour partielle (seuls les champs fournis sont modifiés) :

```bash
curl -X PATCH localhost:8080/coffees/1 \
  -H 'Content-Type: application/json' \
  -d '{"price":60}'
```

À la création, le nom ne doit pas être vide et le prix doit être strictement positif ; à la mise à jour, le prix fourni doit être strictement positif. En cas d'erreur de validation, l'API répond `422 Unprocessable Content` avec un `ProblemDetail` (JSON) listant les erreurs par champ dans la propriété `errors`.

## API `coffeeMachine7`

Mêmes routes que `coffeMachine`, plus :

| Méthode | URL | Description |
|---|---|---|
| `GET` | `/coffees/paged` | Liste paginée (5 éléments par page par défaut), ex. `?page=0&size=10&sort=price` |

Différences notables :

- Le prix doit être compris entre 1 et 200.
- Une erreur de validation renvoie `422` avec un simple objet JSON `{ "champ": "message" }`.
- Spring Boot Actuator expose tous ses endpoints (`/actuator/health` avec le détail, etc.).
- Les threads virtuels sont activés (`spring.threads.virtual.enabled=true`).
- Le niveau de log du `CoffeeController` est réglé sur `error` dans `application.properties`.

## `coffee-hexa-sb4-ok` : architecture hexagonale

Même domaine (cafés), organisé en couches qui ne dépendent que vers l'intérieur :

```
org.formation
├── domain                 # cœur métier, aucune dépendance à Spring
│   ├── model              # Coffee, Review
│   └── port
│       ├── in             # ManageCoffeeUseCase, CoffeeUpdate (ce que l'application offre)
│       └── out            # CoffeeRepositoryPort, TransactionRunner (ce dont elle a besoin)
├── application            # CoffeeService : implémente le use case via les ports out
├── adapter
│   ├── in/web             # CoffeeController, DTO, CoffeeWebMapper (MapStruct)
│   └── out/persistence    # entités JPA, Spring Data, CoffeePersistenceAdapter, SpringTransactionRunner
└── config                 # BeanConfig : instancie CoffeeService comme bean
```

Points clés :

- Le domaine et l'application n'ont aucune annotation Spring ; `CoffeeService` est déclaré dans `BeanConfig`.
- Les transactions passent par le port `TransactionRunner`, implémenté avec `TransactionTemplate` (lecture seule ou lecture/écriture) au lieu de `@Transactional`.
- Les entités JPA (`CoffeeJpaEntity`, `ReviewJpaEntity`) restent dans l'adapter de persistance et sont converties en objets du domaine par `CoffeePersistenceMapper`.
- Les packages du domaine sont `@NullMarked` (JSpecify).

### API

| Méthode | URL | Description |
|---|---|---|
| `GET` | `/coffees` | Liste tous les cafés |
| `GET` | `/coffees/{id}` | Retourne un café, ou 404 s'il n'existe pas |
| `POST` | `/coffees` | Crée un café (201 avec en-tête `Location`) |
| `PATCH` | `/coffees/{id}` | Met à jour le nom et/ou le prix, ou 404 s'il n'existe pas |
| `GET` | `/coffees/with-reviews-naive` | Charge les avis en LAZY, une requête par café (problème **N+1**) |
| `GET` | `/coffees/with-reviews` | Charge cafés et avis en une seule requête (`@EntityGraph`) |

Les deux routes `with-reviews*` renvoient le même JSON : la différence se lit dans les requêtes SQL affichées en console (`spring.jpa.show-sql=true`).

Le prix doit être compris entre 0 et 200. Les erreurs sont renvoyées au format `ProblemDetail` (`spring.mvc.problemdetails.enabled=true`).

Au démarrage, `import.sql` insère trois cafés et trois avis dans une base H2 en mémoire.

Outils disponibles une fois l'application lancée :

- Swagger UI (springdoc) : `http://localhost:8080/swagger-ui.html`
- Console H2 : `http://localhost:8080/h2-console`

## Auteur

David MVOULA

# Spring Boot Course

Travaux pratiques du cours Spring Boot (EPITA). Le dépôt contient cinq projets Maven indépendants.

## Projets

| Dossier | Description |
|---|---|
| `coffeMachine/` | API REST de gestion de cafés : controller, service, repository JPA (H2), DTO, mapper et validation des entrées. |
| `coffeeMachine7/` | Version enrichie de l'API cafés : pagination, logs par niveau, Actuator, threads virtuels, propriétés de configuration et tests (`@WebMvcTest`, `@DataJpaTest`). |
| `demoExplicite/` | Démo d'injection de dépendances avec une configuration **explicite** (`ReportConfig`). |
| `demoimplicite/` | Même démo avec une configuration **implicite** (détection automatique des composants). |
| `demoaop/` | Démo de programmation orientée aspect : l'aspect `Audience` s'exécute avant chaque `Performance.perform()`. |

## Prérequis

- Java 25 (Java 21 suffit pour `demoExplicite` et `demoaop`)
- Maven (le wrapper `./mvnw` est fourni dans chaque projet)

Spring Boot 4.1.1 pour tous les projets, sauf `demoaop` (4.2.0).

## Lancer un projet

```bash
cd coffeMachine        # ou coffeeMachine7 / demoExplicite / demoimplicite / demoaop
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

## Auteur

David MVOULA

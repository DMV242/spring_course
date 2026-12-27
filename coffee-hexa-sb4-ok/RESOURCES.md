# Ressources : architecture hexagonale (Ports & Adapters) en Spring

## Knowledge

- [Article : « Hexagonal architecture », Alistair Cockburn (article original de 2005)](https://alistair.cockburn.us/hexagonal-architecture/)
  La source primaire, écrite par l'inventeur du pattern. Contient l'intention, les définitions de port et d'adapter, et la distinction primaire/secondaire (pilotant/piloté). Utile pour : toute définition, et pour trancher en cas de doute sur le vocabulaire.
- [Livre : _Hexagonal Architecture Explained_, Cockburn & Garrido de Paz (2024)](https://en.wikipedia.org/wiki/Hexagonal_architecture_(software))
  Le livre de référence récent de l'auteur (repéré via Wikipedia, pas encore lu ici). Utile pour : approfondir après l'échéance.
- [Article : « Hexagonal Architecture with Java and Spring », Tom Hombergs (reflectoring.io, 2019)](https://reflectoring.io/spring-hexagonal/)
  Le guide pratique Java/Spring le plus cité : input port / output port / use case / web adapter / persistence adapter. Utile pour : comparer avec ce repo. ⚠️ Il annote le service avec `@Component` et `@Transactional`, alors que ce repo garde le cœur sans Spring (`BeanConfig`, `TransactionRunner`). C'est un bon sujet de comparaison.
- [Livre : _Get Your Hands Dirty on Clean Architecture_, Tom Hombergs](https://leanpub.com/get-your-hands-dirty-on-clean-architecture), avec son [code d'exemple buckpal](https://github.com/thombergs/buckpal)
  Version longue de l'article, avec l'assemblage en Java pur puis avec Spring. Utile pour : le câblage, les tests et les mappings entre couches.
- [ArchUnit User Guide, section 8.1.2 « Onion Architecture »](https://www.archunit.org/userguide/html/000_Index.html)
  `onionArchitecture()` (« also known as Hexagonal Architecture or Ports and Adapters ») vérifie la règle de dépendance dans un test JUnit. Utile pour : la leçon sur la vérification automatique de l'architecture.

## Wisdom (Communities)

- Le prof et les camarades du cours Spring EPITA
  La communauté la plus utile à court terme : ils connaissent ce repo et l'attendu de l'échéance. Utile pour : confronter tes explications (« explique l'hexagone à un camarade »).
- [Stack Overflow, tag `hexagonal-architecture`](https://stackoverflow.com/questions/tagged/hexagonal-architecture)
  Utile pour : les questions précises (« où mettre telle classe ? »).
- [r/softwarearchitecture](https://www.reddit.com/r/softwarearchitecture/)
  Utile pour : les débats de conception (pragmatisme contre pureté, `@Transactional` dans le cœur ou non).

## Gaps

- Doc Spring officielle sur `TransactionTemplate` et sur la gestion programmatique des transactions : à ajouter avant la leçon sur `TransactionRunner`.

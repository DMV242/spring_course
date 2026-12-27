# Mission: Architecture hexagonale en Spring, via le repo coffee-hexa-sb4

## Why
Comprendre le repo `coffee-hexa-sb4` (fourni dans le cours Spring EPITA) au point de pouvoir expliquer pourquoi chaque pièce existe et de l'étendre sans casser l'architecture, avant une échéance d'ici deux semaines (≈ 26/12/2026).

## Success looks like
- Placer n'importe quel fichier du repo dans l'hexagone (domaine, port entrant/sortant, service applicatif, adapter entrant/sortant, config) et dire si un import donné est autorisé.
- Tracer une requête HTTP de bout en bout (controller → port → service → port → adapter → base) en distinguant le sens d'appel et le sens de dépendance.
- Justifier les choix du repo : trois représentations d'un café (DTO / domaine / entité JPA) avec les mappers, `BeanConfig` au lieu de `@Service`, `TransactionRunner` au lieu de `@Transactional`.
- Ajouter une fonctionnalité de bout en bout (ex. : ajouter un avis à un café) en respectant la règle de dépendance.
- Tester le cœur sans Spring et vérifier la règle de dépendance automatiquement (ArchUnit).

## Constraints
- Échéance < 2 semaines : aller à l'essentiel.
- Déjà acquis : injection de dépendances Spring / `@Bean`, Spring Data JPA, inversion de dépendances (le D de SOLID), vocabulaire hexagonal entendu mais encore flou.
- Les leçons sont en français.

## Out of scope
- DDD tactique en profondeur (agrégats, événements de domaine), CQRS, microservices.
- Comparaisons théoriques Clean / Onion / Hexagonal au-delà de ce qui éclaire le repo.

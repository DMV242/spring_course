# Notes de l'enseignant

## Préférences
- Leçons en français.
- Espace d'apprentissage dans le repo (ignoré par git via `.gitignore`).
- Échéance < 2 semaines (≈ 26/12/2026) : leçons courtes, ancrées dans le code du repo.

## Plan provisoire (à ajuster selon les learning records)
1. ✅ 0001 La règle de dépendance : carte du repo, sens d'appel vs sens d'import
2. Trois cafés : `CoffeeDto` / `Coffee` / `CoffeeJpaEntity` et les mappers MapStruct (pourquoi le domaine ne porte pas `@Entity`)
3. Câbler sans annoter le cœur : `BeanConfig` vs `@Service`, `TransactionRunner` vs `@Transactional` (comparer avec Hombergs)
4. Pratique : ajouter « ajouter un avis à un café » de bout en bout (port entrant → service → port sortant → adapter)
5. Tester le cœur sans Spring (fakes des ports sortants) + test ArchUnit `onionArchitecture()`

## Observations sur le repo (matière à leçons)
- Le cœur (domain + application) n'importe que le JDK et jspecify : vérifié avec grep le 12/12/2026.
- `TransactionRunner` est un port sortant « technique » : un bon cas limite.
- `with-reviews-naive` vs `with-reviews` : démonstration N+1 / `@EntityGraph`, reste côté adapter.
- `CoffeePersistenceAdapter.save` fait un findById puis updateEntity pour une entité gérée : la frontière domaine/JPA a un coût.

# ProxiBanque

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

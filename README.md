# Order Management System

Microservice REST API per la gestione degli ordini, costruito con Spring Boot e progettato con priorità su robustezza, sicurezza e performance.

## Stack tecnologico

- **Framework:** Spring Boot (ultima versione stabile)
- **Architettura:** RESTful API
- **Database:** PostgreSQL
- **Sicurezza:** Spring Security con JWT (autenticazione e controllo accessi basato su ruoli)
- **Design:** Domain-Driven Design (DDD)

## Funzionalità

| Operazione | Endpoint |
|---|---|
| Creazione ordine | `POST /orders` |
| Lettura ordine | `GET /orders/{id}` |
| Aggiornamento stato | `PUT /orders/{id}` |
| Cancellazione ordine | `DELETE /orders/{id}` |

## Architettura

Il progetto separa la logica di business dall'infrastruttura.

```
order/
├── domain/          # regole di business, nessuna dipendenza da framework
├── application/     # casi d'uso e controlli di autorizzazione
├── infrastructure/  # adattatori: persistenza JPA, sicurezza, configurazione
└── web/             # controller e DTO HTTP
```

Le dipendenze seguono una sola direzione: `web → application → domain`. L'infrastruttura implementa le porte definite nel dominio.

## Principi

- **Logica isolata:** le regole di business non risiedono nei controller.
- **Validazione rigorosa:** ogni input viene validato prima di essere elaborato.
- **Integrità transazionale:** le operazioni che modificano lo stato sono gestite con confini di transazione precisi.
- **Sicurezza di default:** ogni richiesta richiede un JWT valido; l'accesso è negato per impostazione predefinita.
- **Performance:** query ottimizzate e assenza di pattern N+1.

## Controllo accessi

| Operazione | Ruolo richiesto | Regola aggiuntiva |
|---|---|---|
| `POST /orders` | `CUSTOMER`, `ADMIN` | Il cliente è quello del token |
| `GET /orders/{id}` | `CUSTOMER`, `ADMIN` | Proprietario dell'ordine, oppure `ADMIN` |
| `PUT /orders/{id}` | `CUSTOMER`, `ADMIN` | Cliente solo per annullare; `ADMIN` per avanzare lo stato |
| `DELETE /orders/{id}` | `ADMIN` | Solo ordini in stato `CANCELLED` |

## Transizioni di stato

```
PENDING → CONFIRMED → SHIPPED → DELIVERED
   │           │
   └───────────┴──→ CANCELLED
```

## Requisiti

- Java 21 o superiore
- PostgreSQL 15 o superiore
- Maven o Gradle

## Configurazione

Crea il database:

```sql
CREATE DATABASE ordermanagement;
```

Configura `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ordermanagement
spring.datasource.username=postgres
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=validate
```

## Avvio

```bash
./mvnw spring-boot:run
```

## Esempio di richiesta

```bash
curl -X POST "http://localhost:8080/orders" \
  -H "Authorization: Bearer <TOKEN>" \
  -H "Content-Type: application/json" \
  -d '{"customerId":"...","lines":[{"productName":"Libro","unitPrice":20.00,"quantity":2}]}'
```

## Stato del progetto

In fase di design. Il dominio è definito; controller, persistenza e sicurezza sono da implementare.# order-management-system
# order-management-system
# order-management-system

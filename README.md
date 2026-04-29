In this project I have covered one read and one write scenario.
Read Scenario: Browse theatres currently running the show(movie selected) in the town, including show timing by a chosen date
Write scenario: Book movie tickets by selecting a theatre, timing and preferred seats for the day

High level architecture/design explanation:

Client(Browser/Postman) ---> MovieTheatreShowController ---> Core Business Services(Booking Service & Show Service) --->JPA Repositories -> PostgresDB

The architecture follows the below design principles:

SOLID sesign principles:

1. Single Responsibility( Each service is responsible for only one job)
2. Open/Closed (Booking service is closed for modification because it operates only on a Show aggregate and seat inventory abstraction so new business rules are added by extension
rather than modifying the booking flow.
3. Liskov Substitution: The booking system depends on stable abstractions like Show and seat availability contracts. Any specialized show type, seat status, or inventory strategy
can substitute the existing ones without altering booking behaviour. The ensures the system adheres to the Liskov substitution principle
4. Interface Segregation: Segragated the booking service with the show service so that each has separate contracts.
5. Dependency Inversion: Every dependency is injected via contructor injection

Other design:
1. Atomicity via @Transactional is the most critical runtime guarantee — booking pipeline either fully commits or fully rolls back. Without it, two simultaneous
requests for the same seat could both pass the conflict check.
2. DTO separation protects the API contract from internal model changes. If you rename a field on the BookingSeat entity, the BookingResponse DTO absorbs the change — clients see nothing different.

Notes on Non-functional requirements:

1. Scalability : Sacalble system means how the system behaves in high peak hours, how it handles high read and write traffics also when it is geographically distributed.

   Design decisions:

    1. Read vs write separation
        a. Read heavy flows( browse movies, browse theathres, shows) are optimized separately from write criticak flows such as booking tickets
        b. Read Apis scale horizontally and are cacheable
        c. Write apis prioritize correctness over throughput.

   2. Stateless Services:
       a. All backend services are stateless
       b. Session/state stored in Database/Cache
       c. Enabling horizontal scaling behind a load balancer
       d. Limiting the number of requests coming in per user for certain interval
       e. Api gateway to route request to correct backend services

   4. Database scalability :
      a. Single primary Db for writes
      b. Read replicas for heavy reads/browsing queries

   5. Caching strategy
  
      Cache:
       a. Movie Listing
       b. Theatre listing and show combinations per city/date
      Avoid cache:
       a. Seat Availability
       b. Booking operations

2. Availaibility:
   1. Redundant application instances:
      a. Multiple service instances behind a load balancer
      b. Health checks + auto recovery

   2. Database high availability:
      a. Primary DB for writes
      b. Stand by/replicas for reads
      c. Failover handled by infrastructure(cloud managed DB)
   3. Graceful degradation(Survive Partial failures)
      a. If any service is unavailable/down, fallback to default listings
   4. Deployment strategy:
      a. Rolling deployments(Safe rollback on failure)

3. Security:
   1. Authentication and Authorization:
      a. Role based access(RBAC) : Customer, Theatre partner and admin
      b. Token based authentication(JWT/OAuth2)

   2. API security:
      a. Input validation on all APIs
      b. Rate limiting on booking and search APIs
      c. Avoid exposing internal ids beyond what is necessary

   3. OWASP consideration:
      a. SQL injection: Prevention via parametrized queries
      b. No sensitive data in logs
      c. Strict CORS policies
   4. Data protection
      a. Encrypt sensitive fields(payment tokens, personal data)
      b. Audit logs for booking and cancellation events
      
4. Payment Integration
      a. Support multiple payment methods(Booking service talks to a payment abstraction not a concrete gateway)
      b. Handle payment failures gracefully(marking the failed booking as failed) and releasing the seats automatically
      c. Asynchronous payment handling and payment confirmation via callbacks/webhooks
5. Consistency
      a. Browsing(Eventual Consistency)
      b. Booking seats (Strong consistency)
      c. Payments(Eventual Consistency)
      
      
      
      

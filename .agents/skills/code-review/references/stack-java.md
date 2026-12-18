## Java and Spring Boot conventions

Assumes Spring Boot 4, Spring Framework 7, and Spring Security 7.

### Layers and wiring

- Controllers hold HTTP concerns, services hold business rules, and repositories hold persistence.
- Inject collaborators through the constructor into `final` fields, so a bean is complete and immutable once built. A long constructor means the class does too much.
- Mark each package `@NullMarked` (JSpecify) and use `@Nullable` only where a value may be absent.

### Input and configuration

- Bind request bodies to records with `@Valid` on the controller parameter. Handle `MethodArgumentNotValidException` and `HandlerMethodValidationException`: the method signature decides which one Spring raises.
- Read settings through a `@ConfigurationProperties` record with `@Validated` constraints, not scattered `@Value` fields.

### Data access and transactions

- Put `@Transactional` on public methods of concrete service classes. Spring applies it through a proxy, so a call between methods of the same object starts no transaction.
- Only unchecked exceptions roll back by default. Add `rollbackFor` when a checked exception must undo the work.
- Set `spring.jpa.open-in-view=false`. Boot turns it on for web apps, which lets rendering run lazy queries outside the service transaction. Load what each use case needs in the service with a fetch join or a DTO projection.

### Authorization

- In each `SecurityFilterChain`, order matchers from specific to general, because the first match wins. End with `anyRequest().denyAll()` so a forgotten route fails closed.
- Put rules that depend on arguments or ownership in `@PreAuthorize` on service methods. It needs `@EnableMethodSecurity`, and unannotated methods stay open, so keep the request rules.

### States

- Model a value with several shapes as a sealed type. Write a `sealed interface` with one `record` for each shape. Each record holds only its own fields. Sealed types need Java 17.
- On Java 21 and later, switch over the sealed type and write no `default` branch. The compiler then reports a record that has no case. On Java 17 to 20, pattern matching in `switch` is a preview feature. Use an `instanceof` chain that ends in a throw, so that a missing case fails at run time.
- For a lifecycle, write a state machine. One method takes the current state and an event, and returns the next state as a record. Each state and event pair it lists is an allowed transition. Throw for every other transition.
- A plain enumeration, here an `enum`, is enough when the states carry no data of their own and any state may follow any other.

### Time

- Inject a `java.time.Clock` and call `clock.instant()`. Tests pass `Clock.fixed(...)`.

### Errors and retries

- Translate exceptions in one `@ControllerAdvice` that extends `ResponseEntityExceptionHandler` and returns `ProblemDetail` (RFC 9457).
- Retry with `@Retryable` and `@EnableResilientMethods`. Name the exception types and set `maxRetries`, `delay`, and `jitter`, because the default retries every exception. Retry wraps `@Transactional`, so each attempt gets a new transaction.

### Testing

- Test controllers with `@WebMvcTest` plus `@MockitoBean`, and repositories with `@DataJpaTest`, which rolls back after each test. Keep `@SpringBootTest` for whole flows.
- Run repository tests on the production database engine with Testcontainers and `@ServiceConnection`. Add `@AutoConfigureTestDatabase(replace = Replace.NONE)`, or the slice picks an embedded database found on the classpath.

### Standard library first

The JDK covers most of these needs without a package. Each item except JSON names the first Java release that has it. Use an item only when the project's Java release is at or above that one.

- HTTP client: `java.net.http.HttpClient`, Java 11.
- Multi-line strings: text blocks, Java 15.
- Data carriers: records, Java 16.
- Closed sets of types: sealed classes and interfaces, Java 17, with pattern matching in `switch`, Java 21.
- Hex encoding: `HexFormat`, Java 17.
- Random numbers: `RandomGenerator`, Java 17. For tokens and keys, use `SecureRandom`.
- Blocking I/O at scale: virtual threads, Java 21.
- Ordered collections: `SequencedCollection`, Java 21.
- A file server for prototypes and tests: `jwebserver`, Java 18.
- JSON: the JDK has no JSON API. Use the package the project already has, such as Jackson.

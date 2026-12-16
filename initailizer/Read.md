# ☕ Java Backend Basics

## 1. Client–Server Architecture

In a backend application, the **client** sends a request to the **server**, and the server processes the request and sends a response back.


Client
  ↓
Request
  ↓
Server / Backend
  ↓
Processing
  ↓
Response
  ↓
Client


### Example

When we open a website:


Browser → Backend Server → Database
Browser ← Backend Server ← Database


The backend is responsible for processing business logic, communicating with databases, authentication, APIs, etc.

---

# 2. Port Number

A **port number** identifies a specific network service/application running on a machine.

For example:


http://localhost:8080
                  ↑
              Port Number


A single computer can run multiple applications, and different applications can listen on different ports.

### Example


Spring Boot Application → 8080
Frontend Application     → 3000
Another Backend          → 8081


> **Simple Meaning:**
> Port number helps the operating system identify **which application/service should receive the network request**.

---

# 3. Spring Initializr

**Spring Initializr** is a tool used to quickly create and initialize a Spring Boot project.

It allows us to select:

* Project type
* Programming language
* Spring Boot version
* Java version
* Dependencies
* Group and Artifact name
* Packaging type

It generates the basic project structure and configuration files for us.

A common build tool selected while creating a Spring Boot project is **Maven**.

---

# 4. Maven

**Maven is a build automation and dependency management tool for Java projects.**

Maven helps us:

1. Manage dependencies
2. Build the project
3. Compile source code
4. Run tests
5. Package the application
6. Manage plugins
7. Follow a standard project structure

### Simple Meaning

> **Maven = Dependency Management + Build Automation**

---

# 5. Maven Standard Project Structure

A typical Maven project looks like:


project
│
├── src
│   ├── main
│   │   ├── java
│   │   └── resources
│   │
│   └── test
│       └── java
│
├── target
│
└── pom.xml


### Important folders

`src/main/java`

→ Contains application source code.

`src/main/resources`

→ Contains configuration files and other resources.

`src/test/java`

→ Contains test cases.

`target`

→ Contains generated build output such as `.class` files and JAR files.

---

# 6. `pom.xml`

`pom.xml` stands for **Project Object Model**.

It is the main configuration file of a Maven project.

It contains information such as:

* Project information
* Dependencies
* Plugins
* Build configuration
* Properties
* Packaging information

### Example Dependency

xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>


The `<dependency>` tag tells Maven which external library the project needs.

---

# 7. Super POM

**Super POM** is Maven's default parent POM.

Every Maven project ultimately inherits from Maven's Super POM.

It provides default Maven configurations such as:

* Default directories
* Default plugin configuration
* Repository information
* Default build behavior

### Simple Meaning

> **Super POM = Maven's default parent configuration.**

---

# 8. Effective POM

The **Effective POM** is the final POM configuration that Maven actually uses after combining:

* Our project's `pom.xml`
* Parent POM
* Super POM
* Inherited configurations
* Profiles

You can view it using:

bash
mvn help:effective-pom


### Simple Meaning

> **Effective POM = Final configuration Maven actually uses.**

---

# 9. Maven Repository

A **Maven Repository** is a location where Java dependencies and build artifacts are stored.

There are three important types:

### 1. Local Repository

Stored on our own computer.

Usually:


C:\Users\<username>\.m2\repository


### 2. Central Repository

Maven Central is a public repository containing many Java libraries.

### 3. Remote Repository

A company or team may have its own remote repository for sharing internal artifacts.

---

# 10. Maven Dependency Fetching Flow

When Maven needs a dependency, the general flow is:


pom.xml
   ↓
Check Local Repository (.m2)
   ↓
Dependency found?
   ↓
YES → Use local copy
   │
   NO
   ↓
Download from Remote Repository
   ↓
Maven Central / Company Repository
   ↓
Store dependency in Local Repository
   ↓
Use dependency in project


For example:


C:\Users\hp\.m2\repository


contains downloaded Maven dependencies and artifacts.

---

# 11. Maven Lifecycle

Maven provides predefined **lifecycles** for building and managing a project.

There are three main lifecycles:


1. Clean Lifecycle
2. Default Lifecycle
3. Site Lifecycle


---

# 12. Clean Lifecycle

The Clean lifecycle is used to clean previous build output.

Important command:

bash
mvn clean


It generally removes the:


target/


directory.

---

# 13. Default Lifecycle

The **Default lifecycle** is responsible for building the application.

Important phases include:


validate
   ↓
compile
   ↓
test
   ↓
package
   ↓
verify
   ↓
install
   ↓
deploy


---

## `validate`

Checks whether the project is correctly structured and all required information is available.

bash
mvn validate


---

## `compile`

Compiles the application's source code.

bash
mvn compile


Java source files are compiled into `.class` files.

---

## `test`

Runs unit tests.

bash
mvn test


---

## `package`

Packages the compiled application into a distributable format such as:


.jar
.war


For a Spring Boot application, this commonly produces a JAR file inside:


target/


Example:


target/demo-0.0.1-SNAPSHOT.jar


---

## `verify`

Runs checks to verify that the package is valid and meets quality/integration requirements configured for the project.

bash
mvn verify


---

## `install`

Installs the generated artifact into the **local Maven repository**.

bash
mvn install


For example:


C:\Users\hp\.m2\repository\
    com\
      example\
        demo\
          0.0.1-SNAPSHOT\
            demo-0.0.1-SNAPSHOT.jar


This allows other local Maven projects to use that artifact as a dependency.

---

## `deploy`

Uploads the artifact to a **remote Maven repository**.

bash
mvn deploy


This is useful for sharing libraries/artifacts with other developers, teams, CI/CD systems, or environments.

> **Important:** `deploy` does not directly mean "upload to production." It means publishing the Maven artifact to a configured remote repository.

---

# 14. Site Lifecycle

The **Site lifecycle** is used to generate project documentation and reports.

It can generate things such as:

* Project documentation
* Reports
* Project information
* Dependency reports

---

# 15. Spring Boot

**Spring Boot** is built on top of the Spring Framework and makes it easier to create and run Spring applications.

Spring Boot provides features such as:

* Auto-configuration
* Starter dependencies
* Embedded servers
* Production-ready features
* Easy application setup

### Simple Meaning

> **Spring Framework provides the core capabilities, while Spring Boot simplifies configuration and application development.**

---

# 16. Tight Coupling

**Tight coupling** means one class is strongly dependent on a specific implementation.

Example:

java
class OrderService {

    private PaymentService paymentService =
            new PaymentService();
}


Here, `OrderService` directly creates `PaymentService`.

If we want to change the implementation, we need to modify `OrderService`.

This makes the code:

* Harder to change
* Harder to test
* Less flexible
* More dependent on concrete implementations

---

# 17. Loose Coupling

**Loose coupling** means classes depend on abstractions rather than specific implementations.

For example:


OrderService
     ↓
PaymentService (Interface)
     ↓
 ┌───────────────┐
 ↓               ↓
CardService    UpiService


`OrderService` does not need to know exactly which implementation is being used.

### Simple Meaning

> **Loose coupling = Classes depend on what they need, not on how that dependency is created.**

---

# 18. SOLID Principles

**SOLID** is a set of five Object-Oriented Design Principles that help us write code that is:

* Clean
* Maintainable
* Flexible
* Reusable
* Easier to test

---

## S — Single Responsibility Principle (SRP)

> A class should have **only one responsibility** and therefore only one reason to change.

A class should not handle multiple unrelated responsibilities.

---

## O — Open/Closed Principle (OCP)

> A class should be **open for extension but closed for modification**.

We should be able to add new behavior without constantly modifying existing code.

---

## L — Liskov Substitution Principle (LSP)

> A child class should be usable wherever its parent class is expected without breaking the program.

The child class should correctly follow the behavior expected from the parent.

---

## I — Interface Segregation Principle (ISP)

> A class should not be forced to implement methods that it does not need.

Instead of creating one large interface, prefer smaller and more specific interfaces.

---

## D — Dependency Inversion Principle (DIP)

> High-level classes should depend on **abstractions**, not concrete implementations.

Instead of:


OrderService → CardService


prefer:


OrderService → PaymentService (Interface)
                      ↑
                CardService


This helps achieve **loose coupling**.

---

# 19. Dependency Injection

A class should **ask for what it needs instead of creating everything itself**.

This concept is called **Dependency Injection (DI)**.

For example:


OrderService needs PaymentService


Instead of `OrderService` creating `PaymentService` itself, the dependency is provided from outside.

### Important Point

> **Dependency Injection is a design technique/pattern.**

It can exist independently of Spring.

Spring simply **automates and manages Dependency Injection** through its IoC Container.

---

# 20. Types of Dependency Injection

There are three common types:

### 1. Constructor Injection

java
public OrderService(PaymentService paymentService) {
    this.paymentService = paymentService;
}


### 2. Setter Injection

java
public void setPaymentService(PaymentService paymentService) {
    this.paymentService = paymentService;
}


### 3. Field Injection

java
@Autowired
private PaymentService paymentService;


Constructor Injection is generally preferred.

---

# 21. IoC – Inversion of Control

**IoC means Inversion of Control.**

Normally, our code controls object creation:

java
PaymentService service = new PaymentService();


With Spring, control of object creation and management is given to the **Spring IoC Container**.


Developer
    ↓
Defines classes/configuration
    ↓
Spring IoC Container
    ↓
Creates + manages + connects objects


### Simple Meaning

> **IoC = Giving control of object creation and management to Spring.**

---

# 22. IoC and Dependency Injection Relationship

IoC and DI are closely related.

**IoC** is the broader principle where control is transferred from the application code to a framework/container.

**Dependency Injection** is one of the main techniques used to achieve IoC.


IoC
 ↓
Control is given to Spring
 ↓
Dependency Injection
 ↓
Spring provides required dependencies


### Easy Way to Remember

> **IoC = What is happening?**
> Control of object creation is inverted.

> **DI = How is it achieved?**
> Dependencies are provided from outside.

---

# 23. Spring IoC Container

The Spring IoC Container is responsible for:


Create Objects
     ↓
Manage Objects
     ↓
Connect Objects
     ↓
Inject Dependencies
     ↓
Manage Bean Lifecycle


Objects managed by Spring are called **Beans**.

---

# 24. Ways to Configure Spring

Spring applications can be configured mainly using:

### 1. Annotation-Based Configuration

We use annotations such as:

java
@Component
@Service
@Repository
@Controller
@Configuration
@Bean
@Autowired


Example:

java
@Component
public class PaymentService {
}


---

### 2. XML-Based Configuration

Spring can also be configured using XML files.

Example:

xml
<bean id="paymentService"
      class="com.example.PaymentService"/>


XML configuration was commonly used in older Spring applications. Modern Spring and Spring Boot applications generally prefer annotation-based and Java-based configuration.

---

# 25. Reflection API

**Reflection API** is a Java feature that allows a program to inspect and interact with classes, methods, fields, constructors, and annotations at runtime.

Spring uses reflection internally to:

* Inspect classes
* Read annotations
* Find constructors
* Create objects
* Access dependency information
* Manage Beans

For example, Spring can detect:

java
@Component
public class PaymentService {
}


and understand that `PaymentService` should be managed as a Spring Bean.

---

# ⭐ Complete Backend Flow


Client
  ↓
Request
  ↓
Spring Boot Application
  ↓
Controller
  ↓
Service
  ↓
Repository
  ↓
Database
  ↓
Response
  ↓
Client


And internally:


Spring Boot Starts
        ↓
IoC Container Created
        ↓
Component Scanning
        ↓
Bean Definitions Created
        ↓
Beans Created
        ↓
Dependencies Found
        ↓
Dependency Injection
        ↓
Beans Connected
        ↓
Application Ready


---

# 🧠 Quick Revision

| Concept              | Simple Meaning                             |
| -------------------- | ------------------------------------------ |
| Client               | Sends request                              |
| Server               | Processes request                          |
| Port                 | Identifies a network service               |
| Spring Initializr    | Creates Spring Boot project                |
| Maven                | Builds project + manages dependencies      |
| `pom.xml`            | Maven project configuration                |
| Super POM            | Default parent POM                         |
| Effective POM        | Final POM Maven uses                       |
| Local Repository     | Stores dependencies/artifacts locally      |
| `mvn clean`          | Removes build output                       |
| `mvn compile`        | Compiles source code                       |
| `mvn test`           | Runs tests                                 |
| `mvn package`        | Creates JAR/WAR                            |
| `mvn install`        | Installs artifact locally                  |
| `mvn deploy`         | Publishes artifact remotely                |
| Tight Coupling       | Strong dependency on implementation        |
| Loose Coupling       | Depend on abstractions                     |
| SOLID                | Design principles                          |
| DI                   | Provides dependencies from outside         |
| IoC                  | Spring controls object creation/management |
| IoC Container        | Creates and manages Beans                  |
| Bean                 | Object managed by Spring                   |
| Reflection           | Runtime inspection of classes              |
| `@Component`         | Marks class as Spring Bean                 |
| `@Bean`              | Explicitly creates a Bean                  |
| `@Autowired`         | Automatically injects dependency           |
| `@Primary`           | Default Bean                               |
| `@Qualifier`         | Specific Bean                              |
| `ApplicationCon` | Spring IoC Container                       |

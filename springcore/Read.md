# 🌱 Spring Framework – Core Concepts & IoC

## 1. Dependency

A **dependency** is an object that another class needs to perform its work.

### Example

`OrderService` needs `PaymentService`.

Therefore:

> **PaymentService is a dependency of OrderService.**

---

## 2. Dependency Injection (DI)

**Dependency Injection** means providing the required object to a class from outside instead of creating the object inside the class.

### Without DI
class OrderService {
    PaymentService paymentService = new PaymentService();
}


Here, `OrderService` is responsible for creating its dependency.

### With DI

```java
class OrderService {
    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
```

Here, `PaymentService` is provided from outside.

> **Simple meaning:**
> DI = **Giving the required object to a class instead of letting the class create it itself.**

---

# 3. Spring Framework

**Spring is a Java framework used to build and manage applications.**

It provides many features, including:

* Dependency Injection
* Inversion of Control
* Web Development
* Database Access
* Security
* Transaction Management
* Application Configuration

---

# 4. IoC – Inversion of Control

**IoC (Inversion of Control)** means that Spring takes control of creating and managing objects.

Normally, the developer creates and manages objects using `new`.

With Spring, the **Spring IoC Container** creates and manages those objects.

### Simple Meaning

> Instead of **us managing objects**, **Spring manages them**.

---

# 5. IoC Container

The **IoC Container** is the core part of Spring that creates and manages objects (Beans).

The container is responsible for:

* Finding classes
* Creating objects
* Storing objects
* Connecting required objects
* Injecting dependencies
* Managing bean lifecycle

The commonly used Spring IoC container is:

```java
ApplicationContext
```

---

# 6. `@Component`

`@Component` tells Spring:

> **"Create and manage an object of this class."**

Example:
@Component
public class PaymentService {
}


During component scanning, Spring finds `PaymentService`, creates its object, and stores it as a **Bean** in the IoC container.

---

# 7. Component Scanning

**Component scanning** tells Spring where to search for Spring components.

Spring scans the specified package and its sub-packages for classes annotated with:

* `@Component`
* `@Service`
* `@Repository`
* `@Controller`

Spring then creates beans from these classes and manages them inside the IoC container.

---

# 8. `@Configuration`

`@Configuration` tells Spring that a class contains **configuration information** and may contain bean definitions.

Example:

```java
@Configuration
public class AppConfig {
}
```

It is commonly used together with `@Bean`.

```java
@Configuration
public class AppConfig {

    @Bean
    public PaymentService paymentService() {
        return new PaymentService();
    }
}
```

---

# 9. `ApplicationContext`

`ApplicationContext` is a **Spring IoC Container**.

It manages Spring Beans and provides features such as:

* Creating objects
* Dependency Injection
* Getting beans
* Managing bean lifecycle
* Reading configuration

Example:

```java
ApplicationContext context =
        new AnnotationConfigApplicationContext(AppConfig.class);
```

---

# 10. `getBean()`

`getBean()` is used to get a Bean from the Spring IoC Container.

Instead of creating a new object yourself:

```java
PaymentService service = new PaymentService();
```

you can ask Spring for the already-managed bean:

```java
PaymentService service =
        context.getBean(PaymentService.class);
```

### Simple Meaning

> `getBean()` = **"Spring, give me this bean."**

---

# 11. Reflection

**Reflection** is a Java feature that allows a program to inspect information about a class at runtime.

Reflection can provide information about:

* Class name
* Package name
* Methods
* Fields
* Constructors
* Annotations

Spring uses reflection internally to understand classes, their annotations, constructors, and dependencies and to create and manage objects.

---

# 12. `@Autowired`

`@Autowired` tells Spring to **automatically inject a required dependency**.

For example:

```text
OrderService
      ↓
needs
      ↓
PaymentService
```

If `PaymentService` is a Bean, Spring finds it and provides it to `OrderService`.

### Simple Meaning

> `@Autowired` = **"Spring, automatically provide the required dependency."**

---

# 13. Types of Dependency Injection

There are three common types of Dependency Injection:

### 1. Constructor Injection

The dependency is provided through the constructor.

```java
public OrderService(PaymentService paymentService) {
    this.paymentService = paymentService;
}
```

### 2. Setter Injection

The dependency is provided through a setter method.

```java
@Autowired
public void setPaymentService(PaymentService paymentService) {
    this.paymentService = paymentService;
}
```

### 3. Field Injection

The dependency is directly injected into a field.

```java
@Autowired
private PaymentService paymentService;
```

---

# 14. Why Constructor Injection is Preferred

**Constructor Injection is generally preferred** because:

* Required dependencies are clearly visible.
* Dependencies can be declared as `final`.
* It makes testing easier.
* The object cannot normally be created without its required dependencies.
* It makes the class easier to understand.
* It reduces hidden dependencies.

### Simple Meaning

> **Constructor Injection ensures that a class receives its required dependencies when the object is created.**

---

# 15. How IoC Works

When a Spring Boot application starts, the following process takes place:

### Step 1 – Application Starts

Spring creates the **IoC Container**.

### Step 2 – Component Scanning

Spring scans the application's packages.

### Step 3 – Find Components

Spring finds classes marked with annotations such as:

```text
@Component
@Service
@Repository
@Controller
```

### Step 4 – Create Bean Definitions

Spring creates information about the beans it needs to create.

This information is called a **Bean Definition**.

### Step 5 – Create Beans

Spring creates objects based on the Bean Definitions.

### Step 6 – Store Beans

Spring stores these objects inside the IoC Container.

### Step 7 – Find Dependencies

Spring checks which objects need other objects.

For example:

```text
OrderService → PaymentService
```

### Step 8 – Inject Dependencies

Spring provides the required `PaymentService` object to `OrderService`.

### Step 9 – Application Ready

All required Beans are created and their dependencies are connected.

The application is now ready to use them.

---

# 16. Bean Definition

A **Bean Definition** contains the information Spring needs to create and manage a Bean.

It can contain information such as:

* Bean name
* Bean class
* Dependencies
* Scope
* Configuration
* Lifecycle information

### Simple Meaning

> **Bean Definition = Instructions/metadata that tell Spring how to create and manage a Bean.**

---

# 17. Complete IoC Flow

Think of Spring like this:

```text
Application Starts
        ↓
IoC Container Starts
        ↓
Spring Scans Packages
        ↓
Spring Finds Components
        ↓
Spring Creates Bean Definitions
        ↓
Spring Creates Beans
        ↓
Spring Stores Beans
        ↓
Spring Finds Dependencies
        ↓
Spring Injects Dependencies
        ↓
Beans Are Ready
        ↓
Application Runs
```

---

# 18. Bean Creation in Spring IoC Container

In Spring, objects managed by the IoC Container are called **Beans**.

There are two common ways to create Beans:

1. `@Component`
2. `@Bean`

---

## `@Component` – Automatic Bean Creation

When we use `@Component` on a class, Spring detects that class through **component scanning** and automatically creates and manages its object inside the IoC Container.

```java
@Component
public class PaymentService {
}
```

This approach is mainly used for **our own classes**, where we have access to the source code and can add annotations such as:

```text
@Component
@Service
@Repository
@Controller
```

---

## `@Bean` – Explicit Bean Creation

The `@Bean` annotation is used when we want to explicitly tell Spring **how to create an object**.

It is generally placed inside a `@Configuration` class.

```java
@Configuration
public class AppConfig {

    @Bean
    public PaymentService paymentService() {
        return new PaymentService();
    }
}
```

Here, we explicitly create the object using `new`, and Spring manages the returned object as a Bean.

---

## Why is `@Bean` Useful?

`@Bean` is especially useful for:

* Third-party classes
* Classes from JAR files
* Classes that we cannot modify
* Objects requiring specific constructor values
* Objects requiring custom configuration
* Situations where we want control over object creation

For example, suppose a class comes from a third-party JAR:

```java
ThirdPartyService
```

We normally cannot modify that class and add:

```java
@Component
```

Instead, we can create its Bean ourselves:

```java
@Configuration
public class AppConfig {

    @Bean
    public ThirdPartyService thirdPartyService() {
        return new ThirdPartyService();
    }
}
```

Spring will then manage this object as a Bean.

---

# 19. `@Component` vs `@Bean`

| `@Component`                                          | `@Bean`                                            |
| ----------------------------------------------------- | -------------------------------------------------- |
| Used directly on a class                              | Used on a method                                   |
| Spring discovers the class through component scanning | We explicitly tell Spring how to create the object |
| Commonly used for our own classes                     | Useful for third-party/JAR classes                 |
| Less control over object creation                     | More control over object creation                  |
| Automatically discovered                              | Explicitly declared                                |

### Easy Difference

> `@Component` = **"Spring, discover this class and create its object."**

> `@Bean` = **"Spring, create and manage this object using this method."**

---

# 20. `@Primary`

`@Primary` tells Spring which Bean should be used as the **default choice** when multiple Beans of the same type are available.

For example, suppose we have:

```text
PaymentService
    ↓
 ┌──────────────┐
 ↓              ↓
CardService   UpiService
```

If `CardService` is marked with `@Primary`:

```java
@Primary
@Component
public class CardService implements PaymentService {
}
```

Spring will choose `CardService` when no specific implementation is mentioned.

### Easy Meaning

> `@Primary` = **Default Choice**

---

# 21. `@Qualifier`

`@Qualifier` tells Spring that we want a **specific Bean** when multiple Beans of the same type are available.

For example:

```text
PaymentService
    ↓
 ┌──────────────┐
 ↓              ↓
CardService   UpiService
```

If we specifically want `UpiService`, we can use:

```java
@Autowired
@Qualifier("upiService")
private PaymentService paymentService;
```

### Easy Meaning

> `@Qualifier` = **Specific Choice**

---

# 22. `@Primary` vs `@Qualifier`

| `@Primary`                             | `@Qualifier`                        |
| -------------------------------------- | ----------------------------------- |
| Defines the default Bean               | Defines the specific Bean           |
| Used when no specific Bean is selected | Used when we want a particular Bean |
| Default choice                         | Specific choice                     |

### Easy Trick

```text
@Primary    → Default
@Qualifier  → Specific
```

---

# ⭐ Quick Revision

```text
Dependency
    ↓
Object required by another class

Dependency Injection
    ↓
Providing the required object from outside

IoC
    ↓
Spring takes control of object creation and management

IoC Container
    ↓
Creates + stores + manages Beans

@Component
    ↓
Spring discovers and creates the Bean

@Bean
    ↓
We explicitly tell Spring how to create the Bean

@Autowired
    ↓
Automatically injects a dependency

@Primary
    ↓
Default Bean

@Qualifier
    ↓
Specific Bean

ApplicationContext
    ↓
Spring IoC Container

getBean()
    ↓
Get a Bean from the container

Bean Definition
    ↓
Instructions/metadata for creating and managing a Bean
```

### 🧠 One-Line Concept

> **Spring IoC Container creates and manages Beans, and Dependency Injection connects those Beans together so that classes do not have to create their dependencies themselves.**

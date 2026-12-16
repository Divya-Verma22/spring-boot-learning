Why is Circular Dependency bad?

A circular dependency means:

OrderService
     ↓ needs
PaymentService
     ↓ needs
OrderService
     ↓ needs
PaymentService
     ↓
   🔄

The problem is that both objects need each other before they can be created.

For example:

public OrderService(PaymentService paymentService) {
    this.paymentService = paymentService;
}

To create OrderService, Spring needs a PaymentService.

But:

public PaymentService(OrderService orderService) {
    this.orderService = orderService;
}

To create PaymentService, Spring needs an OrderService.

Why is this considered bad design?
It's usually a sign that the responsibilities of the classes are too tightly connected.
For example:
OrderService ↔ PaymentService

Both services know about each other.

This makes the code:

More tightly coupled
Harder to understand
Harder to test
Harder to maintain
Harder to modify
More difficult to reuse

Ideally, dependencies should flow in one direction:
OrderService
     ↓
PaymentService

rather than:
OrderService
     ↕
PaymentService
But shouldn't Spring Boot support it?
Spring can support some circular dependencies in certain situations, but that doesn't mean circular dependencies are good design.

This is an important distinction.
Constructor injection
With constructor injection:
OrderService(PaymentService paymentService)
PaymentService(OrderService orderService)

Spring Boot generally cannot resolve this circular dependency and the application fails to start.
This is actually helpful because it exposes a design problem early.

What about Setter/Field Injection?
Historically, Spring could sometimes resolve certain circular dependencies involving setter or field injection, because Spring can create an object first and inject the dependency afterward.

Conceptually:

Create OrderService
       ↓
Create PaymentService
       ↓
Inject OrderService into PaymentService
       ↓
Inject PaymentService into OrderService

But this doesn't mean you should intentionally create circular dependencies.

Why does Spring Boot not simply solve it?

Because Spring cannot magically determine the correct business design.

Suppose:
OrderService ↔ PaymentService
Spring could try to make this work technically, but it doesn't know whether:
OrderService should really depend on PaymentService
PaymentService should really depend on OrderService
both responsibilities should be moved to another service
an interface should be introduced
one dependency should be removed

That's a design decision, not a dependency-injection problem.

Better design

Instead of:

OrderService ↔ PaymentService

you might have:

OrderService
     ↓
PaymentService
     ↓
PaymentRepository

or introduce another service:

       OrderService
          ↑
          |
PaymentProcessingService
          |
          ↓
    PaymentService


# Bean Scope

Bean scope tells **how many objects Spring creates for a Bean**.

## 1. Singleton

* It is the **default scope**.
* Only **one object** is created for a Bean.
* Every `getBean()` gets the **same object**.
* Usually created when the application starts → **Eager initialization**.
* `@Lazy` can delay its creation until `getBean()` is called.
* Best for **stateless** services.


getBean() → Object 1
getBean() → Object 1
getBean() → Object 1


---

## 2. Prototype

* A **new object** is created every time `getBean()` is called.
* Objects have their **own separate state**.
* Created only when requested → **Lazy/on-demand creation**.
* Useful when we need **different objects with different states**.


getBean() → Object 1
getBean() → Object 2
getBean() → Object 3


### Easy Trick

* **Singleton → Same object**
* **Prototype → New object**
* **`@Lazy` → Create object later**

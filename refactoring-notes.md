# Refactoring Notes

This document details the code smells identified and the refactoring techniques applied to improve the codebase.

---

## 1. Smell: Long Method (Extract Method)

The original `SystemFlowRunner` contained oversized methods mixing UI, validation, and logic. These were extracted into smaller, single-responsibility methods.

### Key Modifications

| Original Method | Extracted Methods | Location |
| :--- | :--- | :--- |
| `run()` | `handleOperation()`, `addNewSeller()`, `addNewCustomer()`, `addNewVehicle()`, `viewInventory()`, `viewSellerList()`, `viewBuyerList()`, `viewInvoices()` | [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L18-L40) |
| `addCar()` | `getValidInput()`, `createVehicle()` | [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L128-L141) |
| `createOrder()` | `showOrderMenu()` | [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L200-L222) |
| `createInvoice()` | `findBuyer()`, `findSeller()` | [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L245-L255) |

**Extracted Method Definitions:**
- `handleOperation`: [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L42-L56)
- `createVehicle`: [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L156-L189)
- `showOrderMenu`: [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L224-L243)

---

## 2. Smell: Long If-Else Chains (Replace with Switch)

Long `if-else` chains were replaced with concise `switch` statements or expressions.

### Key Modifications

| Logic | Location | Line Numbers |
| :--- | :--- | :--- |
| Main menu dispatch | [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java) | [L43-L55](src/edu/iutcs/cr/SystemFlowRunner.java#L43-L55) |
| Vehicle type creation | [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java) | [L163-L189](src/edu/iutcs/cr/SystemFlowRunner.java#L163-L189) |
| Order operation dispatch | [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java) | [L208-L220](src/edu/iutcs/cr/SystemFlowRunner.java#L208-L220) |

---

## 3. Smell: Feature Envy (Move Behavior to Data Owner)

Methods accessing internal data of other classes were moved to the data owner.

### Case A: `SystemFlowRunner` accessing `SystemDatabase` collections

Direct collection access was replaced with dedicated mutator methods.

**Modifications:**
- **Added Methods:** `addBuyer`, `addSeller`, `addVehicle`, `addInvoice`
    - Location: [SystemDatabase.java](src/edu/iutcs/cr/system/SystemDatabase.java#L56-L82)
- **Usage:**
    - `addSeller`: [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L64)
    - `addBuyer`: [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L82)
    - `addVehicle`: [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L140)
    - `addInvoice`: [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L254)

### Case B: `Invoice` accessing `ShoppingCart` items

Logic to mark vehicles as unavailable was moved from `Invoice` to `ShoppingCart`.

**Modifications:**
- **New Method:** `markVehiclesAsUnavailable()`
    - Location: [ShoppingCart.java](src/edu/iutcs/cr/ShoppingCart.java#L54-L58)
- **Delegation:** `Invoice` now delegates to `ShoppingCart`.
    - Location: [Invoice.java](src/edu/iutcs/cr/Invoice.java#L47-L49)

---

## 4. Smell: God Class / SRP Violation (Extract Class)

`SystemDatabase` handled both data persistence and display logic. Display logic was extracted to `DisplayService`.

### Key Modifications

- **New Class:** `DisplayService`
    - Location: [DisplayService.java](src/edu/iutcs/cr/system/DisplayService.java)
    - Methods: `showInventory` (L16), `showBuyerList` (L27), `showSellerList` (L38), `showInvoices` (L49).
- **Refactored Class:** `SystemDatabase`
    - Location: [SystemDatabase.java](src/edu/iutcs/cr/system/SystemDatabase.java) (Display methods removed).
- **Integration:** `SystemFlowRunner` uses `DisplayService`.
    - Location: [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L26)

---

## 5. Smell: Primitive Obsession (Replace Primitives with Domain Types)

Primitive types were replaced with domain-specific types for safety and clarity.

### Case A: Vehicle Year (`String` -> `int`)
- **Modification:** Changed `year` field and methods to `int`.
- **Location:** [Vehicle.java](src/edu/iutcs/cr/vehicles/Vehicle.java#L15) (Field), [L60](src/edu/iutcs/cr/vehicles/Vehicle.java#L60) (Setter).

### Case B: Person ID (`String` -> `PersonId`)
- **New Class:** `PersonId`
    - Location: [PersonId.java](src/edu/iutcs/cr/persons/PersonId.java)
- **Usage:** `Person` class now uses `PersonId`.
    - Location: [Person.java](src/edu/iutcs/cr/persons/Person.java#L14)

### Case C: Payment Method (`String` -> `PaymentMethod` Enum)
- **New Enum:** `PaymentMethod`
    - Location: [PaymentMethod.java](src/edu/iutcs/cr/persons/PaymentMethod.java)
- **Usage:** `Buyer` class now uses `PaymentMethod`.
    - Location: [Buyer.java](src/edu/iutcs/cr/persons/Buyer.java#L11)

---

## 6. Smell: Refused Bequest / Redundant Serializable

Subclasses redundantly implemented `Serializable` when the parent already did.

### Key Modifications

Removed `implements Serializable` from the following files:

- [Car.java](src/edu/iutcs/cr/vehicles/Car.java#L7)
- [Bus.java](src/edu/iutcs/cr/vehicles/Bus.java#L7)
- [Sedan.java](src/edu/iutcs/cr/vehicles/Sedan.java#L7)
- [SUV.java](src/edu/iutcs/cr/vehicles/SUV.java#L7)
- [Buyer.java](src/edu/iutcs/cr/persons/Buyer.java#L7)
- [Seller.java](src/edu/iutcs/cr/persons/Seller.java#L7)

### Inquiry Outcomes (Brief)

- **Why removing is safe:** if a parent class implements `java.io.Serializable`, every subclass is serializable automatically (inheritance). Declaring it again in the child adds no behavior.
- **Where `Serializable` comes from:** it’s a JDK interface (`java.io.Serializable`), not a project-defined interface.
- **Which project types implement `Serializable` now (directly):**
  - `Vehicle`: [Vehicle.java#L10](src/edu/iutcs/cr/vehicles/Vehicle.java#L10)
  - `Person`: [Person.java#L10](src/edu/iutcs/cr/persons/Person.java#L10)
  - `Invoice`: [Invoice.java#L14](src/edu/iutcs/cr/Invoice.java#L14)
  - `ShoppingCart`: [ShoppingCart.java#L17](src/edu/iutcs/cr/ShoppingCart.java#L17)
  - `SystemDatabase`: [SystemDatabase.java#L17](src/edu/iutcs/cr/system/SystemDatabase.java#L17)
  - `PersonId`: [PersonId.java#L9](src/edu/iutcs/cr/persons/PersonId.java#L9)
  - `PaymentMethod`: [PaymentMethod.java#L8](src/edu/iutcs/cr/persons/PaymentMethod.java#L8)

---

## 7. Smell: Setters with I/O (Separate I/O from Domain Logic)

Setters mixed I/O (Scanner) with data assignment. These were separated.

### Key Modifications

- **Domain Classes:** Setters now take parameters only.
    - [Vehicle.java](src/edu/iutcs/cr/vehicles/Vehicle.java#L43-L78)
    - [Person.java](src/edu/iutcs/cr/persons/Person.java#L29-L48)
- **I/O Logic:** Input reading moved to `SystemFlowRunner`.
    - [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java) (e.g., `readMandatoryString` at [L191](src/edu/iutcs/cr/SystemFlowRunner.java#L191))

### Outcomes 

- **(After removing it from setters):**
  - Main flow and most prompts: [SystemFlowRunner.java#L60](src/edu/iutcs/cr/SystemFlowRunner.java#L60), [#L70](src/edu/iutcs/cr/SystemFlowRunner.java#L70), [#L120](src/edu/iutcs/cr/SystemFlowRunner.java#L120), [#L129](src/edu/iutcs/cr/SystemFlowRunner.java#L129), [#L205](src/edu/iutcs/cr/SystemFlowRunner.java#L205), [#L246](src/edu/iutcs/cr/SystemFlowRunner.java#L246)
  - Main menu choice: [MainMenu.java#L29](src/edu/iutcs/cr/MainMenu.java#L29)
  - Cart actions: [ShoppingCart.java#L32](src/edu/iutcs/cr/ShoppingCart.java#L32), [#L48](src/edu/iutcs/cr/ShoppingCart.java#L48)
  - Payment prompt: [Invoice.java#L41](src/edu/iutcs/cr/Invoice.java#L41)

---

## 8. Smell: Switch Statements (Replace with Factory Pattern)

The `SystemFlowRunner` used a `switch` statement to create different types of vehicles. This violated the Open/Closed Principle, as adding a new vehicle type required modifying the `SystemFlowRunner` class.

### Key Modifications

- **New Interface:** `VehicleFactory`
    - Location: [VehicleFactory.java](src/edu/iutcs/cr/factories/VehicleFactory.java)
- **New Concrete Factories:**
    - `BusFactory`
    - `CarFactory`
    - `HatchbackFactory`
    - `SedanFactory`
    - `SUVFactory`
    - Location: `src/edu/iutcs/cr/factories/`
- **Refactored Class:** `SystemFlowRunner`
    - Used a `Map<Integer, VehicleFactory>` to register factories.
    - Replaced `switch` statement with `vehicleFactories.get(vehicleType).createVehicle(...)`.
    - Location: [SystemFlowRunner.java](src/edu/iutcs/cr/SystemFlowRunner.java#L21-L28) (Map), [L177](src/edu/iutcs/cr/SystemFlowRunner.java#L177) (Usage)

---

## 9. Smell: Duplicated Code (Template Method Pattern)

The concrete factory classes contained duplicated code for printing the vehicle type and prompting for attributes. This was refactored using the **Template Method Pattern**.

### Key Modifications

- **New Abstract Class:** `AbstractVehicleFactory`
    - Implements `VehicleFactory`.
    - Defines the template method `createVehicle` which orchestrates the creation process.
    - Defines abstract methods for subclass-specific behavior: `getVehicleType`, `getAttributePrompt`, `getAttributeValue`, `createConcreteVehicle`.
    - Location: [AbstractVehicleFactory.java](src/edu/iutcs/cr/factories/AbstractVehicleFactory.java)
- **Refactored Concrete Factories:**
    - `BusFactory`, `CarFactory`, `HatchbackFactory`, `SedanFactory`, `SUVFactory` now extend `AbstractVehicleFactory`.
    - They implement the abstract methods to provide specific details.
    - Duplicate print statements and logic were removed.
    - Location: `src/edu/iutcs/cr/factories/`

# Monster Arena RPG ⚔️

A text-based Java RPG where a player fights through monster-filled levels using weapons and shields. It was built for a university Object-Oriented Programming course. The main goal is to show OOP principles in a clear, extensible design.

## Gameplay

- Fight through three levels: **Forest**, **Cave**, and **Dragon**
- Choose a difficulty level
- Equip weapons and shields that wear down and can break
- Level up your player to grow stronger

## OOP Concepts Demonstrated

| Concept | Where it appears |
|---|---|
| **Encapsulation and information hiding** | Private fields with controlled access, such as `Entity.setMaxHealth()` |
| **Inheritance** | `Entity` base class with `Player` and monsters extending it |
| **Abstraction** | Abstract `Level` class with `Level1Forest`, `Level2Cave`, and `Level3Dragon` subclasses |
| **Composition** | Players and monsters hold weapons and shields |
| **Subtyping (multityping)** | Interfaces implemented by several classes |
| **Polymorphism by inclusion** | `GameController` loops over a `List<Level>` and calls each level the same way |
| **Overloading and coercion** | [Add example method names] |
| **Parametric polymorphism** | `CombatService` utility methods using interface-typed parameters |
| **Exception handling** | Custom `InvalidAttackException`, `WeaponBrokenException`, and `InvalidInputException` |
| **Extensibility** | New levels, weapons, or difficulties can be added without changing existing code |

`Difficulty` is implemented as a class with private constructors and `public static final` constants instead of a Java `enum`. This makes the encapsulation mechanics explicit.

## Project Structure

```
src/
├── [package]/
│   ├── Entity.java
│   ├── Player.java
│   ├── Level.java (abstract)
│   ├── Level1Forest.java
│   ├── Level2Cave.java
│   ├── Level3Dragon.java
│   ├── Difficulty.java
│   ├── CombatService.java
│   ├── GameController.java
│   └── exceptions/
```

## Getting Started

Requirements: Java [version] or newer.

```bash
git clone https://github.com/Barry3wooda/[repo-name].git
cd [repo-name]
javac -d out $(find src -name "*.java")
java -cp out [package.Main]
```

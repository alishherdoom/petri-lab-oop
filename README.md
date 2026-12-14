# Petri Lab: Grow Your First Colony

## 1. What the program does
Petri Lab models a colony of microbes living inside a fixed-capacity Petri dish over discrete time ticks. Each `Microbe` tracks its name, species, energy (0–100), size (0.5–10.0), generation, and alive status while enforcing strict validation rules on every constructor and setter. `PetriDish` stores microbes in a plain array, supports feeding, tracks alive counts, finds the strongest microbe, compacts dead microbes with `removeDead()`, and advances simulation time with `tick()`. During each tick, existing microbes burn metabolic energy and eligible microbes divide into new daughter cells placed at the end of the dish.

## 2. How to compile and run
From the repository root (`assignment1-petri-lab/`):

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
![Main](docs/screenshots/out1.jpg)
![Main](docs/screenshots/out2.jpg)
![Main](docs/screenshots/out3.jpg)
![Tests](docs/screenshots/test.jpg)

## 4. Reflection
![Class diagram](docs/classes.png)
- **Why is there no setter for `species`, `energy`, and `generation`?**
  A microbe's species is fixed at creation (`final`), its energy must only change through biological actions (`eat`, `live`, `divide`) rather than arbitrary overrides, and its generation can only increase through division. Leaving out setters protects class invariants so external code cannot mutate identity or break conservation rules.
- **Why does `tick()` save `before`, even though a daughter (`energy <= 50`) could not divide in its first tick anyway?**
  `tick()` must first run `live()` on every existing microbe and then run `divide()` on those same microbes. Saving `before` guarantees that newly added daughters at indexes `before` and above are not processed inside the `divide()` loop of the same tick and keeps the two phases scoped strictly to the pre-tick population.
- **One bug met and how it was fixed:**
  In `Microbe.eat(int food)`, computing `energy + food` directly overflows signed 32-bit `int` when `food` is very large (such as `Integer.MAX_VALUE`), wrapping around to a negative number. Checking `food > 100 - energy` before adding prevents overflow and safely caps `energy` at `100`.

## 5. AI use
- **Which tool was used?**
  Claude (Anthropic).
- **What was it used for?**
  To check my finished project against the assignment requirements, to find problems in the README, the repository structure and missing files, and to ask how to make the class diagram in PlantUML and upload the project to GitHub.
- **Which parts of the code did it touch?**
  The check covered `Microbe`, `PetriDish`, `Main`, `PetriTests` and the README. Claude did not rewrite the code itself. It provided the `AI use` text and a PlantUML template for the diagram.
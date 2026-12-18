# Monsters-inc-snakes-and-ladders

A competitive 100-cell **Monsters Inc.** board game built in **Java** using Object-Oriented Programming (OOP) and an **MVC architecture**. Two players compete as **Scarers** vs. **Laughers**, balancing board position and energy to be the first to reach Boo's Door (cell 99) with at least **1,000 energy**.

## Key Features
- **Full MVC Architecture:** Clean separation between game logic (`engine/`), flow control (`controller/GameController.java`), and user interface (`view/`), launched via `Main.java`.
- **Polymorphic Monster Archetypes:** 4 distinct monster types (`Dasher`, `Dynamo`, `Multitasker`, `Schemer`) with unique passive traits and active power-ups.
- **Dynamic 100-Cell Grid:** Alternating `SCARER` and `LAUGHER` doors with team-wide energy effects, Monster Cells, Conveyor Belts (forward boost), and Contamination Socks (backward hazard + energy drain).
- **Shuffled Card System:** 25-card deck featuring `Swapper`, `Energy Steal`, `Start Over`, `Shield`, and `Confusion` effects with automatic reshuffling.
- **Turn & State Validation:** Custom exceptions, occupancy checks, shield protection, confusion role-swaps, CSV-driven data loading, and unit tests.

## Project Structure
- `cards.csv`, `cells.csv`, `monsters.csv` — Game configuration and entity data
- `src/game/Main.java` — Application entry point
- `src/game/controller/` — `GameController.java` (connects UI actions to the engine)
- `src/game/view/` — Game UI and rendering
- `src/game/engine/` — Core game loop (`Game.java`, `Board.java`, `Constants.java`, `Role.java`)
  - `cards/` — Card hierarchy and deck effects
  - `cells/` — Door, Monster, Transport (Conveyor/Sock), Card, and Normal cells
  - `dataloader/` — CSV parsing and board initialization
  - `exceptions/` — Custom gameplay and validation exceptions
  - `interfaces/` — Shared behavioral contracts
  - `monsters/` — Monster classes, types, and power-up logic
- `src/game/tests/` — Milestone unit tests

## Tech Stack
- **Language:** Java (OOP, MVC)
- **Data:** CSV

## How to Run
1. Open the project folder in your IDE (e.g., VS Code, IntelliJ, Eclipse).
2. Run `src/game/Main.java` (ensure the working directory is the project root so the `.csv` files load properly).

## Team Contributions
- **Dana Ashraf** — Application entry point (`Main.java`), controller (`GameController.java`), and core engine (`Game.java`, `Board.java`, `Constants.java`, `Role.java`).
- **Zein Abdelbaky** — View layer (`view/`) and shared interfaces (`interfaces/`).
- **Rawan Amgad** — Monster archetypes, board cells, transport hazards, and exceptions (`monsters/`, `cells/`, `exceptions/`, `cells.csv`).
- **Mariam Wessam** — Card-effect system, CSV data loader, and unit tests (`cards/`, `dataloader/`, `tests/`, `cards.csv`, `monsters.csv`).

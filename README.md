# Slimy — 2D Puzzle-Platformer

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Architecture](https://img.shields.io/badge/Architecture-OOP%20%26%20ECS-blue?style=for-the-badge)
![VS Code](https://img.shields.io/badge/VS%20Code-007ACC?style=for-the-badge&logo=visual-studio-code&logoColor=white)
![Eclipse](https://img.shields.io/badge/Eclipse-2C2255?style=for-the-badge&logo=eclipse-ide&logoColor=white)
![Aseprite](https://img.shields.io/badge/Aseprite-7D929E?style=for-the-badge&logo=aseprite&logoColor=white)

> **Slimy** is a 2D adventure puzzle-platformer built in **Java** using a custom **Entity Component System (ECS)** architecture. Developed by **Group Tomato123** as a practical study in Object-Oriented Programming (OOP), game physics, and modular software design.

![Slimy Main Menu](previews/menu.png)

---

## 🎥 Gameplay Demo

<video src="previews/gameplay.mp4" controls="controls" muted="muted" style="max-width: 100%;"></video>

_(Note: If the embedded `<video>` player doesn't render on your viewer, [click here to watch/download `previews/gameplay.mp4`](previews/gameplay.mp4) — or drag and drop `gameplay.mp4` into the GitHub README web editor so GitHub auto-generates its native video player.)_

---

## ✨ Key Features

- **Core Split & Merge Mechanic:** Dynamically split one large slime into two smaller slimes (or merge them back together when nearby) to solve environmental puzzles.
- **Asymmetric Character Abilities:**
  - **Big Slime (Blue):** Moves slower and jumps lower, but has the mass to **push heavy boxes**.
  - **Small Slimes (Green & Yellow):** Run faster and jump higher, but cannot push heavy objects.
- **Seamless Character Switching:** Swap control between the two small slimes on the fly while split.
- **Custom 2D Physics & Collision:** Built from scratch with gravity, directional collision detection (`left`, `right`, `top`, `bottom`), and pushable rigidbody interactions.
- **Level Progression & Save System:** Includes a level-select screen that tracks and unlocks the furthest stage reached.
- **Complete Scene Flow:** Menu, Level Select, Active Gameplay, Pause Menu, and Win Screen.

---

## 📸 Screenshots

|            Main Menu            |            Level Select             |
| :-----------------------------: | :---------------------------------: |
| ![Main Menu](previews/menu.png) | ![Level Select](previews/level.png) |

|       Gameplay (Big Slime)       |       Gameplay (Dual Slimes)       |
| :------------------------------: | :--------------------------------: |
| ![Big Slime](previews/split.png) | ![Dual Slimes](previews/merge.png) |

|            Pause Menu             |
| :-------------------------------: |
| ![Pause Menu](previews/pause.png) |

---

## 🎮 Controls

|      Key       | Action                                                                             |
| :------------: | :--------------------------------------------------------------------------------- |
| **`A` / `D`**  | Move left / right                                                                  |
|    **`W`**     | Jump _(hold for a higher jump)_                                                    |
| **`SPACEBAR`** | Split into 2 small slimes / Merge back into 1 big slime _(must be close together)_ |
|    **`R`**     | Switch active slime _(when split)_                                                 |
|   **`ESC`**    | Pause game                                                                         |

---

## 🏗️ Architecture & OOP Design

To move beyond classroom theory and build a maintainable, extensible game engine, **Slimy** combines **Object-Oriented Programming (OOP)** with an **Entity Component System (ECS)** pattern.

### 1. Core System Managers

- **`Game`**: Central game loop executing continuous `update()` (input & scene state) and `render()` (current scene graphics) cycles.
- **`Window` & `GamePanel`**: Manages the application window and custom rendering canvas.
- **`SceneManager`**: Handles transitions across `MenuScene`, `OptionScene`, `LevelScene`, `PauseScene`, and `EndScene`.
- **`KeyManager` & `MouseManager`**: Captures and dispatches keyboard and mouse inputs.
- **`LevelManager` & `FileLoader`**: Loads level layouts and manages progression data.
- **`EntityManager` & `PlayerManager`**: Coordinates entity lifecycles and player state (merged vs. split).

### 2. Entity Component System (ECS)

Game objects (`Player`, `Box`, `Spike`, `ArrowTrap`, `ArrowRush`, `TileBlock`, `Gate`, `Door`, `BombButton`) are composed from reusable components rather than deep inheritance trees:

| Component        | Responsibility                                                                                                         |
| :--------------- | :--------------------------------------------------------------------------------------------------------------------- |
| **`Bounds`**     | Detects overlaps/collisions between entities and emits collision data (`left`, `right`, `top`, `bottom`).              |
| **`Rigidbody`**  | Handles velocity, pushing mechanics, and collision resolution to prevent entities from passing through walls.          |
| **`Physics2D`**  | Applies gravity force to entities that have a `Rigidbody` component.                                                   |
| **`Detector`**   | Accepts a custom `Behavior` in its constructor to trigger specific actions when overlapped by another entity's bounds. |
| **`Controller`** | Translates player input into movement and state changes.                                                               |
| **`Animation`**  | Manages sprite frame sequences via `addAnimation()`.                                                                   |

#### Example Entity Compositions

- **Box:** `Bounds` + `Rigidbody` + `Physics2D`
- **Player:** `Bounds` + `Rigidbody` + `Physics2D` + `Controller` + `Animation`

---

## 🛠️ Tools & Tech Stack

- **Language:** Java
- **IDEs:** Visual Studio Code, Eclipse
- **Art & Level Design:** Aseprite (sprites), Pixilart (level & element design)
- **Packaging:** Launch4j (Java `.jar` to Windows `.exe` wrapper)
- **Version Control:** GitHub Desktop

---

## 🚀 How to Run

### Option 1: Run the `.jar` Directly (Requires Java)

1. Clone or download this repository.
2. Make sure Java is installed, then run:
   ```bash
   java -jar Slimy.jar
   ```

# CoinGame: Optimal Strategy Simulation

A JavaFX application that simulates the **Optimal Strategy for a Game** (Coin Game) using **Dynamic Programming (DP)**. The game calculates the maximum possible score a player can achieve against an equally smart opponent, where coins are picked from either end of a row.

---

## Game Rules & Logic

- A row of coins with positive values is presented.
- Two players take turns picking a coin from **either the left or right end** of the row.
- Both players play optimally to maximize their own score.
- The system utilizes **Dynamic Programming with Memoization** to compute the guaranteed maximum value the first player can collect.

---

## Features

- **Interactive JavaFX GUI:** User-friendly interface to visualize the game setup and results.
- **Dual Input Modes:** \* **Manual Entry:** Add coins one by one dynamically.
  - **File Upload:** Load an array of comma-separated coin values from a `.txt` file.
- **DP Table Visualization:** Generates and displays the exact 2D Dynamic Programming matrix (`DPT`) showing how sub-problems were solved.
- **Input Validation:** Ensures game rules are met (e.g., alert handling for odd-numbered coin sets).

---

## Project Structure

- **`Main.java`**: Launches the JavaFX application environment.
- **`GUIController.java`**: Manages user actions, scene transitions, file loading, and updates the graphical components.
- **`DP.java`**: Contains the core algorithmic logic and mathematical formulas for the coin-picking game tree.
- **`Coin.java`**: Object wrapper holding the integer value for individual coins.

---

## Author

- **Feras Qaq** - [GitHub Profile](https://github.com/ferasqaq-dev)

# BlackJack Card Game

A simple command-line BlackJack game implementation in Java.

## How to Run

### Prerequisites
- Java 22 or higher
- Maven

### Running the Game

1. Clone or download this repository
2. Navigate to the project directory:
   ```bash
   cd CardGame
   ```

3. Compile and run using Maven:
   ```bash
   mvn clean compile
   mvn exec:java -Dexec.mainClass="org.example.BlackJack"
   ```

   Or compile and run directly:
   ```bash
   mvn clean package
   java -cp target/classes org.example.BlackJack
   ```

### How to Play

1. When prompted, enter the number of players (1-4)
2. Each player receives two cards initially
3. Players take turns choosing to "Hit" (H) or "Stand" (S)
4. The dealer plays automatically (hits until reaching 17 or higher)
5. Winners are determined based on who gets closest to 21 without busting

## About This Project

This project was created as a way to get back into backend development. It's not the prettiest in terms of design patterns and best practices, but the goal was to build something quickly and shake off the rust.


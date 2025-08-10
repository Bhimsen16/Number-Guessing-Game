# Number-Guessing-Game
Interactive number guessing game in Java with features like easy, medium, and hard modes

A simple yet exciting Java console game where the player tries to guess a randomly generated number within a limited number of attempts.

## Features
- Choose difficulty levels: Easy, Medium, Hard
- Different ranges and attempts limit per difficulty
- Tracks and displays high score (lowest attempts)
- User-friendly input validation

## How to Play
1. Run the program.
2. Choose a difficulty level.
3. Guess the number within the allowed attempts.
4. Try to beat the high score!
5. Play again as many times as you want.

## Requirements
- Java 8 or higher
- Command line / terminal access

## How to Run
```bash
javac NumberGuessingGame.java
java NumberGuessingGame


## Sample Output

Welcome to Number Guessing Game..

Modes: 
1. Easy -> 1-50 | 10 Attempts Max
2. Medium -> 1-100 | 7 Attempts Max
3. Hard -> 1-200 | 5 Attempts Max

Choose difficulty: 2

Guess a number between 1 and 100
Enter your guess: 59 
Too high! Try again.

Enter your guess: 45
Too high! Try again.

Enter your guess: 30
Too high! Try again.

Enter your guess: 20
Too high! Try again.

Enter your guess: 10
Too low! Try again.

Enter your guess: 13
Too high! Try again.

Enter your guess: 12
Out of attempts! The number was 11

Do you want to play again? (y/n): n
Thanks for playing!

package day4;

public class SnakeLadder {


    public static void main(String[] args) {
        System.out.println("Welcome to Single Player Snake & Ladder Game!");

        int position = 0;      // Starting position
        int diceRolls = 0;     // Count total dice rolls

        while (position < 100) {

            // Roll the die (1–6)
            int die = (int)(Math.random() * 6) + 1;
            diceRolls++;

            // Determine option: 0 = No Play, 1 = Ladder, 2 = Snake
            int option = (int)(Math.random() * 3);

            switch (option) {

                case 0: // No Play
                    System.out.println("No Play → Staying at position " + position);
                    break;

                case 1: // Ladder
                    if (position + die <= 100) {
                        position += die;
                    } else {
                        System.out.println("Ladder roll exceeds 100 → Stay at " + position);
                    }
                    System.out.println("Ladder! Current position: " + position);
                    break;

                case 2: // Snake
                    position -= die;
                    if (position < 0) position = 0; // Restart from 0 if below
                    System.out.println("Snake! Move back by " + die + " → New position: " + position);
                    break;
            }

            // Report dice roll and current position after each turn
            System.out.println("Dice Rolled: " + die + " | Current Position: " + position);
            System.out.println("-----------------------------");
        }

        // Report total number of dice rolls to win
        System.out.println("Congratulations! You reached exactly 100 and won the game!");
        System.out.println("Total dice rolls to win: " + diceRolls);
        }
}

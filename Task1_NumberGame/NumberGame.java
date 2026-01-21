import java.util.Scanner;
import java.util.Random;

/**
 * CODSOFT Java Internship - Task 1
 * NUMBER GUESSING GAME
 * 
 * Features:
 * - Random number generation (1-100)
 * - User guess with feedback (too high/too low)
 * - Limited attempts per round
 * - Multiple rounds support
 * - Score tracking system
 * 
 * @author Vikas
 */
public class NumberGame {
    
    private static final int MIN_RANGE = 1;
    private static final int MAX_RANGE = 100;
    private static final int MAX_ATTEMPTS = 10;
    
    private Scanner scanner;
    private Random random;
    private int totalScore;
    private int roundsPlayed;
    private int roundsWon;
    
    public NumberGame() {
        scanner = new Scanner(System.in);
        random = new Random();
        totalScore = 0;
        roundsPlayed = 0;
        roundsWon = 0;
    }
    
    /**
     * Main game loop
     */
    public void startGame() {
        printWelcomeBanner();
        
        boolean playAgain = true;
        
        while (playAgain) {
            roundsPlayed++;
            System.out.println("\n" + "=".repeat(50));
            System.out.println("              ROUND " + roundsPlayed);
            System.out.println("=".repeat(50));
            
            playRound();
            
            System.out.print("\n🔄 Do you want to play another round? (yes/no): ");
            String response = scanner.next().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }
        
        displayFinalScore();
        scanner.close();
    }
    
    /**
     * Play a single round of the game
     */
    private void playRound() {
        int secretNumber = random.nextInt(MAX_RANGE - MIN_RANGE + 1) + MIN_RANGE;
        int attemptsLeft = MAX_ATTEMPTS;
        boolean guessedCorrectly = false;
        
        System.out.println("\n🎯 I'm thinking of a number between " + MIN_RANGE + " and " + MAX_RANGE);
        System.out.println("📊 You have " + MAX_ATTEMPTS + " attempts to guess it!\n");
        
        while (attemptsLeft > 0 && !guessedCorrectly) {
            System.out.print("Attempt " + (MAX_ATTEMPTS - attemptsLeft + 1) + "/" + MAX_ATTEMPTS + " - Enter your guess: ");
            
            // Input validation
            while (!scanner.hasNextInt()) {
                System.out.print("❌ Invalid input! Please enter a number: ");
                scanner.next();
            }
            
            int guess = scanner.nextInt();
            attemptsLeft--;
            
            if (guess < MIN_RANGE || guess > MAX_RANGE) {
                System.out.println("⚠️  Please guess a number between " + MIN_RANGE + " and " + MAX_RANGE);
                attemptsLeft++; // Don't count invalid range as an attempt
            } else if (guess == secretNumber) {
                guessedCorrectly = true;
                int pointsEarned = calculateScore(MAX_ATTEMPTS - attemptsLeft);
                totalScore += pointsEarned;
                roundsWon++;
                
                System.out.println("\n🎉 CONGRATULATIONS! You guessed it right!");
                System.out.println("🔢 The number was: " + secretNumber);
                System.out.println("📈 Attempts used: " + (MAX_ATTEMPTS - attemptsLeft));
                System.out.println("⭐ Points earned this round: " + pointsEarned);
            } else if (guess < secretNumber) {
                System.out.println("📈 Too LOW! Try a higher number. (" + attemptsLeft + " attempts left)");
            } else {
                System.out.println("📉 Too HIGH! Try a lower number. (" + attemptsLeft + " attempts left)");
            }
        }
        
        if (!guessedCorrectly) {
            System.out.println("\n😔 Sorry! You've run out of attempts.");
            System.out.println("🔢 The secret number was: " + secretNumber);
            System.out.println("⭐ Points earned this round: 0");
        }
    }
    
    /**
     * Calculate score based on attempts used
     * Fewer attempts = higher score
     */
    private int calculateScore(int attemptsUsed) {
        // Max score is 100, decreases by 10 for each attempt
        return Math.max(100 - (attemptsUsed - 1) * 10, 10);
    }
    
    /**
     * Display final score and statistics
     */
    private void displayFinalScore() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           🏆 GAME OVER - FINAL RESULTS 🏆");
        System.out.println("=".repeat(50));
        System.out.println("📊 Rounds Played: " + roundsPlayed);
        System.out.println("✅ Rounds Won: " + roundsWon);
        System.out.println("❌ Rounds Lost: " + (roundsPlayed - roundsWon));
        System.out.println("🎯 Win Rate: " + String.format("%.1f", (roundsWon * 100.0 / roundsPlayed)) + "%");
        System.out.println("⭐ Total Score: " + totalScore);
        System.out.println("=".repeat(50));
        System.out.println("\n👋 Thanks for playing! See you next time!");
    }
    
    /**
     * Print welcome banner
     */
    private void printWelcomeBanner() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("     🎮 WELCOME TO THE NUMBER GUESSING GAME 🎮");
        System.out.println("              CODSOFT Java Internship");
        System.out.println("                    Task 1");
        System.out.println("=".repeat(50));
        System.out.println("\n📜 RULES:");
        System.out.println("   • I will think of a number between 1 and 100");
        System.out.println("   • You have " + MAX_ATTEMPTS + " attempts to guess it");
        System.out.println("   • I'll tell you if your guess is too high or low");
        System.out.println("   • Fewer attempts = Higher score!");
        System.out.println("   • Play multiple rounds to maximize your score");
    }
    
    /**
     * Main method - Entry point
     */
    public static void main(String[] args) {
        NumberGame game = new NumberGame();
        game.startGame();
    }
}

import java.util.Random;
import java.util.Scanner;

public class GuessingGame {

    public static void main(String[] args) {

        char playAgain;
        int bestScore = 0;

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

do {

System.out.println("Choose Difficulty");
System.out.println("1. Easy (1-50)");
System.out.println("2. Medium (1-100)");
System.out.println("3. Hard (1-500)");

int choice = sc.nextInt();

int maxNumber;

switch(choice) {
    case 1:
        maxNumber = 50;
        break;
    case 2:
        maxNumber = 100;
        break;
    case 3:
        maxNumber = 500;
        break;
    default:
        maxNumber = 100;
}

        int secretNumber = random.nextInt(maxNumber) + 1;

        int guess = 0;
        int attempts = 0;
        int score = 100; 
        long timeTaken = 0;
        long startTime = System.currentTimeMillis();

        System.out.println("================================");
        System.out.println("WELCOME TO THE GUESSING GAME");
        System.out.println("Guess a number between 1 and " + maxNumber);
        System.out.println("================================");

            while (guess != secretNumber) {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess < 1) {
                System.out.println("Please enter a number greater than 0");
                   continue;
            }
            
            attempts++;
            score -= 5;

            if (guess > secretNumber) {

    if (guess - secretNumber > 20) {
        System.out.println("Way too high!");
    }
    else {
        System.out.println("A little high!");

        if ((guess - secretNumber) <= 10) {
    System.out.println("Smart Hint: You're very close!");
} 
    }

            }
else if (guess < secretNumber) {

    if (secretNumber - guess > 20) {
        System.out.println("Way too low!");
    }
    else {
        System.out.println("A little low!");

    if ((secretNumber - guess) <= 10) {
    System.out.println("Smart Hint: You're very close!");
}    
    }
    
} 
else {

    long endTime = System.currentTimeMillis();

    timeTaken = (endTime - startTime) / 1000;

    System.out.println("Congratulations, Correct Guess!");
    System.out.println();
    System.out.println("Time Taken: " + timeTaken + " seconds");
}
}

    System.out.println();

System.out.println("================================");
System.out.println("         GAME RESULTS            ");
System.out.println("================================");
System.out.println("Attempts   : " + attempts);
System.out.println("Score      : " + score);

if(score > bestScore){
    bestScore = score;
    System.out.println("NEW HIGH SCORE!");
}

System.out.println("Best Score : " + bestScore);
System.out.println("Time Taken : " + timeTaken + " seconds");
System.out.println("================================");

System.out.println(); 
   
            System.out.print("Do you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);
           } while (playAgain == 'Y' || playAgain == 'y');

            System.out.println("Thank you for playing!");
            sc.close();
    }
} 
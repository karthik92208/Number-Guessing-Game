package Task4;

import java.util.*;
public class NumberGuessingGame {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int count = 0;
        int systemNumber = random.nextInt(100) + 1;
        System.out.println("\n<==================== Number Guessing Game ===================>\nGuess a number between (1-100).");
        while(true) {
            System.out.print("Enter your guess : ");
            int userNumber = sc.nextInt();

            if (userNumber > systemNumber) {
                System.out.println("Too high, Try again : ");
            } else if (userNumber < systemNumber) {
                System.out.println("Too low, Try again : ");
            } else {
                System.out.println("Congratulations, you guessed the right number in " + (count + 1) + " attempts.");
                break;
            }
            count++;
        }
        sc.close();
    }
}

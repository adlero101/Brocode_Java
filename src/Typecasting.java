import java.util.Scanner;

public class Typecasting {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int winningScore = 1000; //Set the max score of a game

        System.out.println("Type your current score here.");
        int userScore = scanner.nextInt(); //asks the user for their score

        double percentage = (double) winningScore / userScore * 100.0d;
        /* the percentage of the user's current score relative to their current score
            Convert the user's score to double to ensure that division is accurate
         */

        System.out.println("The user's percentage is: " + percentage + "!");

    }
}

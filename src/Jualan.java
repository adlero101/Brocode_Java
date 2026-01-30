
import java.util.Scanner;

public class Jualan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("What's the name of the item? ");
        String name = scanner.nextLine();

        System.out.println("What's the quantity of your " + name + " ?");
        int item = scanner.nextInt();

       System.out.println("What's the price of your " + name + "(s) in American dollars?");
       float price = scanner.nextFloat();


       float totalCost = item * price;
       char currency = '$';

        System.out.println("Analyzing price.........................");

        System.out.println("Your total price: " + currency + totalCost) ;







    }
}

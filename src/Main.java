public class Main {
    public static void main(String[] args) {
        System.out.println("Hello");

        int age = 18;
        String name = "Adlero"; //ignore the green lines
        double GPA = 3.99; //no quotes in number
        boolean Valedictorian = true; // boolean should be lowercase

        System.out.println(name);

        if(Valedictorian){  //again, this is not an error
            System.out.println("You are the vale!");
        }

        else{
            System.out.println("You're not the vale.");
        }

        String name_again = "Adlero";
        String hobby = "Coding";
        String email = "I don't have an email.";

        String color = "black";
        String car = "Mercedes s-class 450";
        String year = "2030";
        char currency = '$'; //always single quote
        double price = 9999999999.9999999999;
        boolean forSale = true;


        System.out.print("Your choice is " + color + " " + year + " " + car);
        System.out.println("The price would be " + currency + " " + price);

        if(forSale){
            System.out.println("The item is for sale.");
        }
        else{
            System.out.println("It's  not for sale.");
        }


        System.out.println("Your hobby is: " + hobby);
        System.out.println("Your GPA is " + GPA);

        // Primitive memories are the integers, doubles, single chars, and booleans. They are stored in stack
        //Reference memory are the strings, stored in heap.






    }
}
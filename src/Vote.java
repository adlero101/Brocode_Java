public class Vote {
    public static void main(String[] args) {
        int CitizenAge = 25;
        boolean Citizen = true;

        if (CitizenAge >= 18) {
            System.out.println("You are old enough");

            if (Citizen) {
                System.out.println("And you are also a citizen\nYou are eligible to vote");
            } else  {
                System.out.println("You have to be a citizen in order to vote.");}



        }
        else {
            System.out.println("Not old enough to vote.");
        }
    }
}
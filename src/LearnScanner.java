import java.util.Scanner;

public class LearnScanner {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Who art thou?"); //add ln to make the input and output on a different line
        String name =  scanner.nextLine(); //if u don't want scanner to read the space


        System.out.print("Enter your age \n");
        int age = scanner.nextInt();

        System.out.println("Are you a student? (true/false)");
        boolean isStudent = scanner.nextBoolean();

        System.out.print("What is your GPA?");
        double GPA = scanner.nextDouble();




        System.out.println("Hello " + name);
        System.out.println("You are" + age + " years old.");
        System.out.println("This is your GPA: " + GPA);
        System.out.println("Student: " + isStudent);




        String desire = scanner.nextLine();



        scanner.close();
    }

}
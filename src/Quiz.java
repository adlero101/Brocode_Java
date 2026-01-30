import java.util.Scanner;


public class Quiz {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Hi, welcome to the genius quiz. Answer accordingly: ");
        System.out.println("First, who is the first president of Indonesia? (answer with letter) \n a. Jokowi \n b. Jesus \n c. Prabowo \n d. Soekarno");

        String ans1 = scanner.nextLine();

        if (ans1.equals("d")) {
            System.out.println("Not bad. Let's proceed");
        } else {
            System.out.println("Uh oh, you lost");
            System.exit(0);
        }

        System.out.println("Who's the handsomest brothers in the world? \n a. AdleroHoly \n b. Wright brothers \n c. Duffer Bros \n d. Mario Bros");
        String ans2 = scanner.nextLine();
        if (ans2.equals("a")) {
            System.out.println("You got it right!");
        } else {
            System.out.println("Isn't it obvious?????");
            System.exit(0);
        }


        System.out.println("WHo has the biggest muscle \n a. Arnold N \n b. Ronnie Coleman \n c. Jesus \n d. subacon");
        String ans3 = scanner.nextLine();
        if (ans3.equals("c")) {
            System.out.println("Thou shalt not use My name in vain.");
        } else {
            System.out.println("Aw mannnn");
            System.exit(0);
        }

        System.out.println("Who is the vocalist of OneRepublic? \n a. Ryan Reynolds  \n b. Ryan Gosling \n c. Ryan Tedder \n d. subacon");
        String ans4 = scanner.nextLine();
        if (ans4.equals("d")) {
            System.out.println("Who made this quiz again?");
        } else {
            System.out.println("It's not about the correct answers....");
            System.exit(0);
        }

        System.out.println("Last one, what's the best car? \n a. Lamborghini Coutach  \n b. Porche 911 \n c. Alphard Old-gen \n d. Wuling Formo");
        String ans5 = scanner.nextLine();
        if (ans5.equals("d")) {
            System.out.println("Mission respect passed.");
        } else {
            System.out.println("Ur a disappointment (hiks)");
            System.exit(0);

            scanner.close();
        }


        System.out.println("If you win\n \n \n \n \n \n \n \n \n \n well cool");











    }
}

import java.util.Scanner;


public class RectangleArea {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Gimme the LENGTH of the rectangle: ");
        double length = scanner.nextDouble();

        System.out.println("Gimme the height of ur rectangle: ");
        double height = scanner.nextDouble();

     double area = length * height;

     System.out.println("This is the area of ur rectangle:  " + area + " sq. units");




    }
}

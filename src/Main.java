import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int x, y, z;

        System.out.print("Enter the first number: ");
        x = input.nextInt();
        System.out.print("Enter the second number: ");
        y = input.nextInt();
        System.out.print("Enter the third number: ");
        z = input.nextInt();


        if (x >= y && x >= z) {
            System.out.println("The largest number is: " + x);

            if (y >= z)
                System.out.println("The second largest number is: " + y);
            else
                System.out.println("The second largest number is: " + z);

        } else if (y >= x && y >= z) {
            System.out.println("The largest number is: " + y);

            if (x >= z)
                System.out.println("The second largest number is: " + x);
            else
                System.out.println("The second largest number is: " + z);

        } else {
            System.out.println("The largest number is: " + z);

            if (x >= y)
                System.out.println("The second largest number is: " + x);
            else
                System.out.println("The second largest number is: " + y);
        }

        input.close();
    }
}
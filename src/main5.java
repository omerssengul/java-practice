import java.util.Scanner;
public class main5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number;
        int count = 0;
        int sum = 0;
        do  {
            System.out.print("Enter a number(0 to stop): ");
            number = input.nextInt();
            if (number != 0) {
                sum += number;
                count++;
            }
        }while (number != 0);

        System.out.println("You entered " + count + "numbers.");
        System.out.println("You entered " + sum + "numbers.");

        input.close();
    }
}
import java.util.Scanner;
public class dumenden {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start number: ");
        int start = sc.nextInt();

        System.out.print("Enter end number: ");
        int end = sc.nextInt();

        int i = start;

        while (i <= end) {
            System.out.println(i + " " + i*i + " " + i*i*i);
            i++;
        }

        sc.close();
    }
}
public class main4 {
    public static void main(String[] args) {
        int x = 5;
        System.out.println("Using while loop");
        while (x < 5) {
            System.out.println("This won't print anything");

        }

        System.out.println("Using do-while loop");
        do {
            System.out.println("This will print only once");
        } while (x < 5);


    }
}
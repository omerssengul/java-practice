public class main2 {
    public static void main(String[] args) {
        int i = 10;
        System.out.println("Using only while");
        while (i <= 25) {  //with only while
            System.out.println(i + " " + (i*i) + " " + (i*i*i));
            i++;
        }
    }
}
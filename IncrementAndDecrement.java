import java.util.Scanner;

public class IncrementAndDecrement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = 2;
        System.out.println(a++);
        System.out.println(a);
        System.out.println(++a);
        System.out.println(a);

        int b = sc.nextInt();
        int c = ++b;
        int c0 = c;
        System.out.println(c0);
        int d = ++c;
        System.out.println(d);

        char alphabet = 'A';
        char alphabet0 = ++alphabet;
        System.out.println(alphabet0);
    }
}

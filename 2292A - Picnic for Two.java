import java.util.Scanner;

public class Main {

    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    static int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int l = sc.nextInt();
            int a = sc.nextInt();
            int b = sc.nextInt();

            int g1 = gcd(l, a);
            int g2 = gcd(l, b);

            int commonStep = lcm(g1, g2);

            int answer = l / commonStep;

            System.out.println(answer);
        }
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            int n = sc.nextInt();

            int[] a = new int[n];
            int min = Integer.MAX_VALUE;
            int sum = 0;

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();

                sum += a[i];
                min = Math.min(min, a[i]);
            }

            int answer = sum - min * n;

            System.out.println(answer);
        }
    }
}

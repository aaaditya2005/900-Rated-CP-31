import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            while (t-- > 0) {
                int n = sc.nextInt();
                int[] p = new int[n];
                int maxK = 0;

                for (int i = 0; i < n; i++) {
                    p[i] = sc.nextInt();
                    int diff = Math.abs(p[i] - (i + 1));
                    maxK = gcd(maxK, diff);
                }

                System.out.println(maxK);
            }
        }
        sc.close();
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}

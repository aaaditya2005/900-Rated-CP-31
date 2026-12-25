import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();

            boolean possible = false;
            long newA = 2 * b - c;
            if (newA > 0 && newA % a == 0) possible = true;
            if ((a + c) % 2 == 0) {
                long newB = (a + c) / 2;
                if (newB > 0 && newB % b == 0) {
                     possible = true;
                }
            }
            long newC = 2 * b - a;
            if (newC > 0 && newC % c == 0) {
                possible = true;
            }
            System.out.println(possible ? "YES" : "NO");
        }
        sc.close();
    }
}

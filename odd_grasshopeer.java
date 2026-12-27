import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long x0 = sc.nextLong();
            long n = sc.nextLong();
            
            long rem = n % 4;
            long del = 0;

            if (rem == 1) del = -n;
            else if (rem == 2) del = 1;
            else if (rem == 3) del = n + 1;

            long ans = (x0 % 2 == 0) ? (x0 + del) : (x0 - del);
            System.out.println(ans);
        }
        sc.close();
    }
}

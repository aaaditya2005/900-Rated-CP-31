import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            char[] s = sc.next().toCharArray();
            s[s.length - 1] = s[0];
            System.out.println(new String(s));
        }
        sc.close();
    }
}

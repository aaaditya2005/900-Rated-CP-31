import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            while (n-- > 0) {
                String s = sc.next();
                String t = sc.next();

                int[] freq = new int[26];
                for (int i = 0; i < t.length(); i++) freq[t.charAt(i) - 'A']++;

                boolean[] keep = new boolean[s.length()];
                for (int i = s.length() - 1; i >= 0; i--) {
                    int idx = s.charAt(i) - 'A';
                    if (freq[idx] > 0) {
                        keep[i] = true;
                        freq[idx]--;
                    }
                }

                StringBuilder result = new StringBuilder();
                for (int i = 0; i < s.length(); i++) {
                    if (keep[i]) result.append(s.charAt(i));
                }

                if (result.toString().equals(t)) System.out.println("YES");
                else System.out.println("NO");
            }
        }
        sc.close();
    }
}

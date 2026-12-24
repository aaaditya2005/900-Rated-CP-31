import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            HashMap<Integer, Integer> freqMap = new HashMap<>();
            int maxfreq = 0;

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                int count = freqMap.getOrDefault(x, 0) + 1;
                freqMap.put(x, count);
                maxfreq = Math.max(maxfreq, count);
            }

            int rem = n - maxfreq;
            int ans = rem; 

            while (rem > 0) {
                ans++; 
                rem -= maxfreq; 
                maxfreq *= 2;
            }
            System.out.println(ans);
        }
        sc.close();
    }
}

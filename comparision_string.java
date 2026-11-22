import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int max = 1;
            int curr = 1;
            int i = 1;
            while(i<n){
                if(s.charAt(i) == s.charAt(i-1)) curr++;
                else curr = 1;
                max = Math.max(max, curr);
                i++;
            }
            System.out.println(max+1);
        }
        sc.close();
    }
}

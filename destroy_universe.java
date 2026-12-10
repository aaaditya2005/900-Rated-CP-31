import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();
            while (t-- > 0) {
                int n = sc.nextInt();
                int blocks = 0;
                boolean positive = false;
                
                for (int i = 0; i < n; i++) {
                    int x = sc.nextInt();
                    if (x > 0) {
                        if (!positive){
                            blocks++;
                            positive = true;
                        }
                    }else  positive = false;
                }
                System.out.println(Math.min(blocks, 2));
        }
        sc.close();
    }
}

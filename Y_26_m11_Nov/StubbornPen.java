package Y_26_m11_Nov;

import java.util.Scanner;

public class StubbornPen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            boolean isRed = true;
            int ans = 0;

            int len = sc.nextInt();

            String str = sc.next();

            
            for(int j = 0; j < len; j++) {
                boolean curIsRed = str.charAt(j) == 'R';
                if(isRed == curIsRed) {
                    isRed = !isRed;
                } else {
                    ans++;
                }

            }
            System.out.println(ans);

            sc.close();
        }
    }
}

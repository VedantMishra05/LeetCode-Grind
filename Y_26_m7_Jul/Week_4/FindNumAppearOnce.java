package Y_26_m7_Jul.Week_4;

public class FindNumAppearOnce {
    private static int findNum(int[] arr) {
        int num = 0;
        for(int n: arr) {
            num = num ^ n;
        }

        return num;
    }

    public static void main(String[] args) {
        System.out.println(findNum(new int[] {1, 3, 5, 3, 5, 2, 1, 6, 6}));
    }
}
// same num ^ same num = zero
package Y_26_m7_Jul.Week_4;

public class MissingNumber {
    private static int find(int[] arr) {
        int sum = 0, n = arr.length, total = n * (n + 1) / 2;

        for(int num: arr) {
            sum += num;
        }

        return total - sum;
    }

    public static void main(String[] args) {
        System.out.println(find(new int[] {9,6,4,2,3,5,7,0,1}));
    }
}

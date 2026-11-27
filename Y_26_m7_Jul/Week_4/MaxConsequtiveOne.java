package Y_26_m7_Jul.Week_4;

public class MaxConsequtiveOne {
    
    private static int maxOnes(int[] arr) {
        int count = 0, maxCount = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == 1) count++;
            else {
                if(count != 0) {
                    maxCount = Math.max(maxCount, count);
                    count = 0;
                }
            }
        }
        return maxCount;
    }

    public static void main(String[] args) {
        System.out.println(maxOnes(new int[] {1, 0, 0, 1, 1, 1, 1, 0, 1, 0, 1, 1}));
    }
}

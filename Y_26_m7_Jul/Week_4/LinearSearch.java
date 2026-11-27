package Y_26_m7_Jul.Week_4;

public class LinearSearch {
    
    private static int linearSearch(int[] arr, int target) {
        int n = arr.length;

        for(int i = 0; i < n; i++) {
            if(arr[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 4, 6, 7, 0, 8};
        System.out.println(linearSearch(arr, 0));
    }
}

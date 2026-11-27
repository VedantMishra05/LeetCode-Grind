package Y_26_m7_Jul.Week_4;

import java.util.Arrays;

public class SortZeroOneTwo {
    
    private static  int[] sort(int[] arr) {
        int low = 0, mid = 0, high = arr.length - 1;

        while(mid <= high) {
            if(arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            } else if(arr[mid] == 1) mid++;
            else {
                int temp = arr[high];
                arr[high] = arr[mid];
                arr[mid] = temp;
                high--;
            }
        }        

        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {2, 0, 1, 2, 2, 0, 1, 0, 2, 1, 1, 0, 2, 0, 1};

        System.out.println(Arrays.toString(sort(arr)));
    }
}

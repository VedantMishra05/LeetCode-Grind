package Y_26_m7_Jul.Week_4;

import java.util.Arrays;

public class MoveZeroToEnd {
    
    private static int[] move(int[] arr) {    // does not preserve order
        int n = arr.length, i = 0, j = n - 1;

        while(i < j) {
            if(arr[i] != 0) {
                while(i < j && arr[i] != 0) i++;
            }
            if(arr[j] == 0) {
                while(i < j && arr[j] == 0) j--;
            }

            if(i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++; j--;
            }
        }

        return arr;
    }

    private static int[] moveZero(int[] arr) {   // preserves order
        int n = arr.length, j = 0;

        for(int i = 0; i < n; i++) {
            if(arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                j++;
            }
        }

        return arr;
    }

    public static void main(String[] args) {
        int[] arr = {1, 0, 4, 0, 5, 6, 0, 0, 3, 0, 5};

        System.out.println(Arrays.toString(moveZero(arr)));
        System.out.println(Arrays.toString(move(arr)));
    }
}

package Y_26_m8_Aug.Week_3.Practice_Set_1;

import java.util.Arrays;

public class BasicTraversal {
    
    private static void maxAndMinAndTotalSum(int[] arr) {
        int max = arr[0], min = arr[0], sum =0;
        for(int n: arr) {
            max = Math.max(max, n);
            min = Math.min(min, n);
            sum += n;
        }
        System.out.println("Max element: " + max);
        System.out.println("Min element: " + min);
        System.out.println("Summ of all elements: " + sum);
    }

    private static void countPosNegNeu(int[] arr) {
        int pos = 0, neg = 0, neu = 0;
        for(int n: arr) {
            if(n > 0) pos++;
            else if(n < 0) neg++;
            else neu++;
        }
        System.out.println("Positive: " + pos + "; Negative: " + neg + "; Neutral: " + neu);
    }

    private static void reverseArray(int[] arr) {
        int i = 0, j = arr.length - 1;
        while(i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }
        System.out.println(Arrays.toString(arr));
    }

    private static void secLarAndIsSorted(int[] arr) {
        int max = arr[0], secMax = Integer.MIN_VALUE;
        for(int n: arr) {
            if(n > max) {
                secMax = max;
                max = n;
            } else if(n < max && n > secMax) secMax = n;
        }
        if(secMax == Integer.MIN_VALUE) System.out.println("No distinct second largest.");
        else System.out.println("Second Largest: " + secMax);
        
        boolean isSorted = true;
        for(int i = 1; i < arr.length; i++) {
            if(arr[i] < arr[i - 1]) {
                System.out.println("Array is not sorted.");
                isSorted = false;
                break;
            }
        }
        if(isSorted) System.out.println("Array is sorted.");
    }

    private static String moveZeroes(int[] arr) {
        int j = 0;
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] != 0) {
                arr[j] = arr[i];
                j++;
            }
        }
        while(j < arr.length) {
            arr[j] = 0;
            j++;
        }

        return Arrays.toString(arr);
    }
}

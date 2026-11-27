package Y_26_m7_Jul.Week_4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class IntersetionTwoSortedArray {
    
    private static int[] intersection(int[] a, int[] b) {
        int i = 0, j = 0;
        List<Integer> list = new ArrayList<>();
        while(i < a.length && j < b.length) {

            if(a[i] < b[j]) i++;
            else if(a[i] > b[j]) j++;
            else {
                list.add(a[i]);
                i++; j++;
            }

        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7, 9, 12};
        int[] arr2 = {2, 4, 6, 7, 10, 11, 12, 15};

        System.out.println(Arrays.toString(intersection(arr1, arr2)));
    }
}

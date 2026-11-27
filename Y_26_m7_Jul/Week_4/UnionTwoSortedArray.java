package Y_26_m7_Jul.Week_4;

import java.util.Arrays;

public class UnionTwoSortedArray {
    
    private static int[] union(int[] a, int[] b) {
        int u = a.length + b.length;
        int[] union = new int[u];

        int i = 0, j = 0, k = 0;
        while(i < a.length && j < b.length) {
            if(a[i] <= b[j]) {
                union[k++] = a[i++];
            } else {
                union[k++] = b[j++];
            }
        }
        while(i < a.length) union[k++] = a[i++]; 
        while(j < b.length) union[k++] = b[j++];

        return union;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7, 9, 12};
        int[] arr2 = {2, 4, 6, 8, 10, 11, 15};

        System.out.println(Arrays.toString(union(arr1, arr2)));
    }
}

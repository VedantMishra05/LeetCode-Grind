package Y_26_m8_Aug.Week_3.Practice_Set_1;

import java.util.*;

public class PatternMixing {
    
    private static List<Integer> twoSum(int[] arr, int k) {
        Set<Integer> set = new HashSet<>();
        for(int n: arr) {
            if(set.contains(k - n)) return Arrays.asList(n, k-n);
            set.add(n);
        }
        return Collections.emptyList();
    }

    private static boolean containsDuplicate(int[] arr) {
        
    }
}

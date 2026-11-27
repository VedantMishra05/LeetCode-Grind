package Y_26_m7_Jul.Week_4;

import java.util.HashMap;

public class LongestSubarrayWithSumK {
    
    private static int lengthOfLongest(int[] arr, int k) {  // returns just the length of the longest subarray
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0, maxLen = 0;

        map.put(0, -1);

        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
            
            if(map.containsKey(sum - k)) {
                maxLen = Math.max(maxLen, i - map.get(sum - k));
            }
            
            if(!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }
        return maxLen;
    }

    private static int[] longestSubarray(int[] arr) {  // returns the longest subarray
        StringBuilder a = new StringBuilder();
        a.append("[ ");
        for(int i = 0; i < arr.length; i++) {
            
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        
    }
}

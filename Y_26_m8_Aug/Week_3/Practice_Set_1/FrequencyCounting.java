package Y_26_m8_Aug.Week_3.Practice_Set_1;

import java.util.*;

public class FrequencyCounting {
    
    private static void freq(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n: arr) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    private static void firstDup(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        boolean found = false;
        for(int n: arr) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        for(int n: arr) {
            if(map.get(n) > 1) {
                System.out.println("First duplicate is " + n);
                found = true;
                break;
            }
        }
        if(!found) System.out.println("There are no duplicates.");
    }

    private static void firstNonRepeating(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        boolean found = false;

        for(int n: arr) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        for(int n: arr) {
            if(map.get(n) == 1) {
                System.out.println("First non-repeating element is: " + n);
                found = true;
                break;
            }
        }
        if(!found) System.out.println("No non-repeating character.");
    }

    private static void maxFreq(int[] arr) {
        if(arr.length == 0) { System.out.println("Array is empty."); return;}

        Map<Integer, Integer> map = new HashMap<>();
        for(int n: arr) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }
        
        int maxFreq = 0, mostFrequent = arr[0];
        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            if(entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                mostFrequent = entry.getKey();
            }
            
        }
        System.out.println("Most frequent element: " + mostFrequent + " with frequency " + maxFreq);
    }

    // don't need two maps for this
    private static void sameFreq(int[] arr1, int[] arr2) {
        if(arr1.length != arr2.length) { System.out.println("Arrays do not have the same frequency."); return; }

        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < arr1.length; i++) {
            map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);
            map.put(arr2[i], map.getOrDefault(arr2, 0) - 1);
        }
        for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
            if(entry.getValue() != 0) {
                System.out.println("Arrays do not have the same frequency.");
                return;
            }
        }
        System.out.println("Both arrays have the same frequency.");
    }

    private static void mutipleTimesElements(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n: arr) map.put(n, map.getOrDefault(n, 0) + 1);

        List<Integer> list = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry: map.entrySet()) if(entry.getValue() > 1) list.add(entry.getKey());
        System.out.println(list);
    }

    // Boyer-Moore
    private static void majorityElement(int[] arr) {
        int currCandidate = 0, count = 0;
        for(int n: arr) {
            if(count == 0) currCandidate = n;
            if(n == currCandidate) count++;
            else count--;
        }
        
        // Verify the majority element
        count = 0;
        for(int n: arr) if(n == currCandidate) count++;
        System.out.println(count > arr.length / 2 ? "Majority element is: " + currCandidate : "No majority element exists in the array.");
    }

    private static void twiceElements(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n: arr) map.put(n, map.getOrDefault(n, 0) + 1);

        List<Integer> list = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry: map.entrySet()) if(entry.getValue() == 2) list.add(entry.getKey());
        System.out.println(list);
    }

    private static void intersectionOfArrays(int[] arr1, int[] arr2) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int n: arr1) map.put(n, map.getOrDefault(n, 0) + 1);

        List<Integer> list = new ArrayList<>();
        for(int n: arr2) {
            if(map.getOrDefault(n, 0) >  0) {
                list.add(n);
                map.put(n, map.get(n) - 1);
            }
        }
        System.out.println(list);
    }
}

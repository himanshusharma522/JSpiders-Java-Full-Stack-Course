package com.inheritance.home;

import java.util.HashMap;
public class PrefixSumHashMap {
	public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 1, 1};
        int target = 3;

        // Map: prefixSum → frequency
        HashMap<Integer, Integer> map = new HashMap<>();
        
        map.put(0, 1); // Important: prefix sum 0 appears once initially

        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {
            prefixSum += num;

            // Check if (prefixSum - target) exists
            if (map.containsKey(prefixSum - target)) {
                count += map.get(prefixSum - target);
            }

            // Store/update frequency of current prefix sum
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        System.out.println("Count = " + count);
    }
}

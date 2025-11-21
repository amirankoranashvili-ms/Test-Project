package org.example.DSA;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ConcatArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 4};
        int[] b = findErrorNums(a);

        System.out.println(Arrays.toString(b));
    }

    static int[] doubleArray(int[] arr) {
        int n = arr.length;
        int[] res = new int[2 * n];

        System.arraycopy(arr, 0, res, 0, n);
        System.arraycopy(arr, 0, res, n, n);

        return res;
    }

    static int[] shuffleArray(int[] nums, int n) {
        int l = nums.length;
        int[] res = new int[l];

        for (int i = 0; i < l; i++) {
            if (i < n) res[2 * i] = nums[i];
            else res[(i - n) * 2 + 1] = nums[i];
        }

        return res;
    }

    static int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int l = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                l++;
            } else {
                max = Integer.max(max, l);
                l = 0;
            }
        }

        return Integer.max(max, l);
    }

    static int[] findErrorNums(int[] nums) {
        int l = nums.length;
        Map<Integer, Integer> occurrences = new HashMap<>();

        for (int i = 1; i <= l; i++) {
            occurrences.put(i, 0);
        }

        for (int num : nums) {
            if (occurrences.containsKey(num)) {
                occurrences.remove(num);
            } else {
                occurrences.put(num, 2);
            }
        }

        int copy = -1;
        int original = -1;
        for (Integer i : occurrences.keySet()) {
            if (occurrences.get(i) == 0) copy = i;
            else original = i;
        }

        return new int[]{copy, original};

    }

    public int[] smallerNumbersThanCurrent(int[] nums) {
        return null;
    }
}

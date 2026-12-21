package com.huylq.algorithms.array.leetcode.easy;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

  public static void main(String[] args) {
    int[][] testCases = {
        {2, 7, 11, 15},
        {3, 2, 4},
        {3, 3},
        {0, 4, 3, 0},
        {-3, 4, 3, 90},
        {5, 5, 5, 5},
        {1, 3, 5, 7},
        {-10, 10},
        {1, 2, 3},
        {}
    };

    int[] targets = {
        9, 6, 6, 0, 0, 10, 8, 0, 10, 5
    };

    for (int i = 0; i < testCases.length; i++) {
      int[] resultBruteForce = bruteForceSolution(
          testCases[i], targets[i]
      );

      int[] resultHashMap = hashMapSolution(
          testCases[i], targets[i]
      );

      System.out.println(
          "(resultBruteForce) Test " + (i + 1) + ": "
              + Arrays.toString(resultBruteForce)
      );

      System.out.println(
          "(resultHashMap) Test " + (i + 1) + ": "
              + Arrays.toString(resultBruteForce)
      );

      System.out.println("--------------------------");
    }
  }

  // Time Complexity O(n*n) - 2 nested for loop
  // Space Complexity O(1)
  public static int[] bruteForceSolution(int[] nums, int target) {
    var n = nums.length;
    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        if (nums[i] + nums[j] == target) {
          return new int[]{i, j};
        }
      }
    }
    return new int[]{};
  }

  // Time Complexity O(n) - The loop iterates at most n times
  // Space Complexity O(n) - In the worst case, the HashMap stores up to n key-value pairs
  public static int[] hashMapSolution(int[] nums, int target) {
    var n = nums.length;
    HashMap<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < n; i++) {
      var finding = target - nums[i];
      if (!map.containsKey(finding)) {
        map.put(nums[i], i);
      } else {
        return new int[]{map.get(finding), nums[i]};
      }
    }

    return new int[]{};
  }

}

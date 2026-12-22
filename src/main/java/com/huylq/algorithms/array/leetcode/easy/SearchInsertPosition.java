package com.huylq.algorithms.array.leetcode.easy;

import java.util.Arrays;

public class SearchInsertPosition {

  public static void main(String[] args) {
    int[][] testCases = {
        {1, 3, 5, 6},
        {1, 3, 5, 6},
        {1, 3, 5, 6},
        {1, 3, 5, 6},
        {1, 3, 5, 6},
        {},
        {1},
        {1}
    };

    int[] targets = {5, 2, 7, 0, 6, 5, 0, 2};
    int[] expected = {2, 1, 4, 0, 3, 0, 0, 1};

    for (int i = 0; i < testCases.length; i++) {
      int result = arraySolution(testCases[i], targets[i]);

      System.out.printf(
          "Test %d | nums: %s | target: %d | expected: %d | actual: %d | %s%n",
          i + 1,
          Arrays.toString(testCases[i]),
          targets[i],
          expected[i],
          result,
          result == expected[i] ? "PASS" : "FAIL"
      );
    }
  }

  public static int arraySolution(int[] nums, int target) {
    var n = nums.length;

    if (n == 0) return 0;

    for (int i = 0; i < n; i++) {
      if (nums[i] == target || nums[i] > target) {
        return i;
      }
    }

    return n;
  }

  public static int binarySearchSolution(int[] nums, int target) {
    // Return to this problem when learn binary search algorithm
    return 0;
  }
}
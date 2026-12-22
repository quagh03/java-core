package com.huylq.algorithms.array.leetcode.easy;

import java.util.Arrays;

public class RemoveElement {

  public static void main(String[] args) {

    // Test case 1: Normal case
    test(new int[]{3, 2, 2, 3}, 3, 2);

    // Test case 2: Multiple occurrences
    test(new int[]{0, 1, 2, 2, 3, 0, 4, 2}, 2, 5);

    // Test case 3: Empty array
    test(new int[]{}, 1, 0);

    // Test case 4: Element does not exist
    test(new int[]{1, 2, 3, 4, 5}, 6, 5);

    // Test case 5: All elements need to be removed
    test(new int[]{2, 2, 2, 2}, 2, 0);

    // Test case 6: Only one element, remove it
    test(new int[]{1}, 1, 0);

    // Test case 7: Only one element, keep it
    test(new int[]{1}, 2, 1);

    // Test case 8: No elements need to be removed
    test(new int[]{1, 2, 3}, 4, 3);

    // Test case 9: Remove elements at the beginning
    test(new int[]{2, 2, 1, 3, 4}, 2, 3);

    // Test case 10: Remove elements at the end
    test(new int[]{1, 2, 3, 2, 2}, 2, 2);

  }

  private static void test(int[] nums, int val, int expected) {
    int[] original = Arrays.copyOf(nums, nums.length);

    int result = solution(nums, val);

    boolean passed = result == expected;

    for (int i = 0; i < result; i++) {
      if (nums[i] == val) {
        passed = false;
        break;
      }
    }

    // Get valid elements after modification
    int[] modified = Arrays.copyOfRange(nums, 0, result);

    System.out.println("Input:    nums = " + Arrays.toString(original)
        + ", val = " + val);

    System.out.println("Expected: k = " + expected);
    System.out.println("Actual:   k = " + result);

    System.out.println("Modified array: " + Arrays.toString(modified));

    System.out.println("Result: " + (passed ? "PASSED" : "FAILED"));
    System.out.println("--------------------------------");
  }

  public static int solution(int[] nums, int val) {
    var n = nums.length;
    if (n == 0) return 0;

    var k = 0;

    for (int i = 0; i < n; i++) {
      if (nums[i] != val) {
        nums[k++] = nums[i];
      }
    }

    return k;
  }

}
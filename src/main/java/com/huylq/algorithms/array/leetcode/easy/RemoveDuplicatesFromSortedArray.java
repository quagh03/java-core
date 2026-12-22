package com.huylq.algorithms.array.leetcode.easy;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesFromSortedArray {

  public static void main(String[] args) {

    int[][] testCases = {
        {1, 1, 2},
        {0, 0, 1, 1, 1, 2, 2, 3, 3, 4},
        {1, 2, 3, 4, 5},
        {1, 1, 1, 1, 1},
        {1},
        {},
        {-3, -3, -2, -1, -1, 0, 0, 1}
    };

    for (int i = 0; i < testCases.length; i++) {
      int[] nums = testCases[i].clone();

      int[] arrayNums = nums.clone();
      int[] setNums = nums.clone();

      int arrayResult = arraySolution(arrayNums);
      int setResult = setSolution(setNums);

      System.out.println("Test case " + (i + 1));
      System.out.println("Input:         " + Arrays.toString(nums));

      System.out.println("Array solution: " + arrayResult
          + " -> " + Arrays.toString(Arrays.copyOf(arrayNums, arrayResult)));

      System.out.println("Set solution: " + setResult
          + " -> " + Arrays.toString(Arrays.copyOf(setNums, setResult)));

      System.out.println("________________________________________________");
    }
  }

  public static int arraySolution(int[] nums) {
    if (nums.length == 0){
      return 0;
    }
    var k = 1;
    for (int i = 1; i < nums.length; i++) {
      if (nums[i] != nums[k-1]) {
        nums[k] = nums[i];
        k++;
      }
    }
    return k;
  }

  public static int setSolution(int[] nums) {
    Set<Integer> set = new LinkedHashSet<>();
    for (int num : nums) {
      set.add(num);
    }
    var k = 0;
    for (int i : set) {
      nums[k++] = i;
    }
    return k;
  }
}
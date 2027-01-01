/*
Split into Sorted Subsequences
Solved
Difficulty: MediumAccuracy: 70.65%Submissions: 1K+Points: 4
Given an arr[] of integers, partition the array into the minimum number of subsequences such that every subsequence is strictly decreasing. Return the minimum number of subsequences required.

Note: A subsequence is formed by deleting zero or more elements from the array without changing the relative order of the remaining elements.

Examples:

Input: arr[] = [3, 5, 1, 2]
Output: 2
Explanation: We can split the array into two subsequences. [3, 1], [5, 2] Both are strictly decreasing subsequence.
Input: arr[] = [3, 3, 3]
Output: 3
Explanation: We need strictly decreasing subsequences so 3 subsequence is required i.e. [3], [3] and [3].
Constraints:

1 ≤ arr.size() ≤ 105
1 ≤ arr[i] ≤ 109

*/

import java.util.ArrayList;

class Solution {
  public int minDecreasingSub(ArrayList<Integer> arr) {
    // code here
    int[] tails = new int[arr.size()];
    int size = 0;

    for (int x : arr) {
      // upper bound: first index with tails[idx] > x
      int lo = 0, hi = size;
      while (lo < hi) {
        int mid = (lo + hi) / 2;
        if(tails[mid] > x) hi = mid;
        else lo = mid + 1;
      }
      
      tails[lo] = x;
      if(lo == size) size++;
    }
    
    return size;
  }
}
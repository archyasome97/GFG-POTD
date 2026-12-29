/*
Minimum Subsets with Distinct
Solved
Difficulty: EasyAccuracy: 86.91%Submissions: 842+Points: 2
Given an integer array arr[], divide its elements into minimum number of subsets such that no subset contains duplicate elements.

Examples:
Input: arr[] = [1, 2, 3, 4]
Output: 1
Explanation: All elements are distinct, so the entire array can be placed in a single subset: [1, 2, 3, 4].
Input: arr[] = [1, 2, 3, 3]
Output: 2
Explanation: Since the element 3 appears twice, at least two subsets are required. We can partition the array into two subsets [1, 2, 3] and [3] or [1, 3] and [2, 3] such that both subsets have distinct elements.
Constraints:

1 ≤ arr.size() ≤ 105
1 ≤ arr[i] ≤ 109

 */

import java.util.HashMap;

class Solution {
  public int minSubsets(int[] arr) {
    HashMap<Integer, Integer> freq = new HashMap<>();
    int maxCount = 0;

    for (int x : arr) {
      int count = freq.getOrDefault(x, 0) + 1;
      freq.put(x, count);
      if (count > maxCount) {
        maxCount = count;
      }
    }

    return maxCount;
  }
}

/*
class Solution {
  public int minSubsets(int[] arr) {
    HashMap<Integer, Integer> freq = new HashMap<>();
    int maxCount = 0;

    for (int x : arr) {
      freq.put(x, freq.getOrDefault(x, 0) + 1);
        maxCount = Math.max(maxCount,freq.get(x));
    }

    return maxCount;
  }
}
*/
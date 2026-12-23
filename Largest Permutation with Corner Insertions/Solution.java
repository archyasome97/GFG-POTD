/*
Largest Permutation with Corner Insertions

Difficulty: EasyAccuracy: 71.89%Submissions: 851+Points: 2
Given an array arr[] of positive integers, construct a result array with the lexicographically largest possible permutation and the following conditions.

Result array is initially empty.
Process the elements of arr[] from left to right.
For each processed element of arr[], insert it either at the beginning or at the end of the result array.
Examples:

Input: arr[] = [3, 1, 2, 4]
Output: [4, 3, 1, 2]
Explanation: Insert 3 into the empty array. Append 1 and 2 at the end, then insert 4 at the beginning to obtain the lexicographically largest permutation.
Input: arr[] = [2, 5, 1, 7, 3]
Output: [7, 5, 2, 1, 3]
Explanation: Insert 2 at the beginning, followed by 5 and 7 at the beginning. Append 1 and 3 at the end to obtain the lexicographically largest permutation.
Input: arr[] = [1, 2, 3, 4]
Output: [4, 3, 2, 1]
Explanation: Insert each element at the beginning to obtain the lexicographically largest permutation.
Constraints:

1 ≤ arr.size() ≤ 105
1 ≤ arr[i] ≤ 109
 */

/*
The Largest Permutation with Corner Insertions problem (featured on GeeksforGeeks) asks you to construct the lexicographically largest possible array from an input array arr[] by processing its elements from left to right and inserting each element either at the beginning (front) or the end (back) of an initially empty result array.

Greedy Approach

To maximize the array lexicographically, you always want the largest available number as far to the left as possible. Because elements are processed sequentially and can only be placed at the current ends, you can maintain a double-ended queue (Deque):
1. Initialize: Insert the first element arr[0] into the empty deque.
2. Compare & Insert: For every subsequent element arr[i] (from 1 to n - 1):
	• If arr[i] >= dq.peekFirst() (greater than or equal to the current leftmost element), insert it at the front (addFirst) so it becomes the new leading element.
	• Otherwise, insert it at the back (addLast) so it doesn't push down a larger leading element.
3. Return: Convert the deque into a list or array.
(Note: Using >= instead of > ensures that if a duplicate of the current maximum arrives later, placing it at the front keeps the larger values grouped toward the left, which is always lexicographically better or equal.)

Example Walkthrough

Input: arr = [3, 1, 2, 4]
• Start with 3: Deque = [3]
• Process 1: 1 < 3 → push to back → Deque = [3, 1]
• Process 2: 2 < 3 → push to back → Deque = [3, 1, 2]
• Process 4: 4 >= 3 → push to front → Deque = [4, 3, 1, 2]
• Output: [4, 3, 1, 2]

*/

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;


class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        Deque<Integer> dq = new ArrayDeque<Integer>();
        
        if(arr==null || arr.length==0){
            return new ArrayList<Integer>();
        }
        
        int n = arr.length;
        dq.addFirst(arr[0]);
        
        for(int i=1;i<n;i++){
            if(arr[i]>=dq.peekFirst())
                dq.addFirst(arr[i]);
            else
                dq.addLast(arr[i]);
        }
        
        
        return new ArrayList<>(dq);
    }
}

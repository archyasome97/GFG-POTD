/*
Original Array from Prefix Sums
 */

import java.util.ArrayList;

public class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        int n = presum.length;
      
        for(int i=n-1;i>0;i--){
            presum[i] = presum[i] - presum[i-1];
        }
        
        ArrayList<Integer> res = new ArrayList<>();
        for(int val :presum){
            res.add(val);
        }
        
        return res;
    }
}

// class Solution {
//     public ArrayList<Integer> decodeArray(int[] presum) {
//         // code here
//         int n = presum.length;
//         ArrayList<Integer> res = new ArrayList<>();
        
//         res.add(presum[0]);
//         for(int i=1;i<n;i++){
//             int val = presum[i] - presum[i-1];
//             res.add(val);
//         }
        
//         return res;
//     }
// }
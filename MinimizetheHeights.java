import java.util.Arrays;
class Solution {
  public int getMinDiff(int[] arr, int k) {

    int n = arr.length;
    Arrays.sort(arr);

    int ans = arr[n-1] - arr[0];
    for (int i = 1; i < n; i++) {
      if (arr[i] - k >= 0) {
        int mi = Math.min(arr[0] + k, arr[i] - k);
        int mx = Math.max(arr[n - 1] - k, arr[i - 1] + k);
        ans = Math.min(ans, mx - mi);
      }
      
    }

    return ans;
  }
}

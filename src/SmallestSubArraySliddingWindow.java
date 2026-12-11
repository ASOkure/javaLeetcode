public class SmallestSubArraySliddingWindow {
    static int smallestSubarray(int[] arr, int x) {
    int n = arr.length;
    int minLen = n + 1;   // bigger than any possible answer
    int sum = 0;
    int left = 0;


    for ( int right = 0; right < n ;  right++){

        sum += arr[right];

        while (sum > x) {               // valid window: try to shrink
            minLen = Math.min(minLen, right - left + 1);
            sum -= arr[left];
            left++;
        }
    }
        return minLen == n + 1 ? 0 : minLen;   // 0 means no subarray found
    }
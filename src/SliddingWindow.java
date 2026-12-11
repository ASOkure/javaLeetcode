public class SliddingWindow {

    public static int maxSumFixedWindow(int[] arr, int k){
        int maxSum = 0 ;

 for ( int i = 0; i < k; i++){  // first window

     maxSum += arr[i]; // window sum
 }
        int windowSum = maxSum;
     for (int i = k; i < arr.length; i++){



         windowSum += arr[i] - arr[i-k];

         maxSum = Math.max(maxSum,windowSum);

     }

     return maxSum;
    }
}

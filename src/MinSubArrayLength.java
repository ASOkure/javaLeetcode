public class MinSubArrayLength {
    int[] arr = {2, 3, 1, 2, 4, 3};

    public static int minSubArrayLen(int target, int[] arr){
        //find length of the smallest subarray whose sum is greater than target
        // if no such array exist return 0

        int left = 0;
        int minLength = Integer.MAX_VALUE; // start with something larger than any real length
        int windowSum = 0;

        for (int right = 0; right < arr.length; right++) {
            windowSum += arr[right]; // expand window by including arr[right]

            while (windowSum >= target) {
                // record length, then try shrinking from the left
             int length =    right - left + 1;

              minLength = length;
                windowSum -= arr[left];
                left++;
            }
            }

    return  minLength;
    }
}

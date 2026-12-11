public class MaxSubArray {

    public static void main ( String []args) {

        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
// expected max = 6  (subarray [4, -1, 2, 1])
    }
    }


        public static int maxSubArraySum ( int[] arr) {


            int right;
            int min = Integer.MAX_VALUE;
            int smallestNegative = arr[0];
            int biggestNegative = 0;

            int windowSum = 0;

            for (right = 0; right < arr.length; right++) {
                if (arr[right] == min && arr[right] < smallestNegative) {
                    biggestNegative = smallestNegative;

                }

                windowSum += arr[right] + arr[biggestNegative];
            }
        }
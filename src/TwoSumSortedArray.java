import java.util.Arrays;

public class TwoSumSortedArray {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 11, 15};
        int target = 14;
   System.out.println( Arrays.toString(twoSum(arr, 14)));
// expected: {6, 8}  (6 + 8 = 14)
    }

    public static int[] twoSum(int[] arr, int target) {

        if (arr == null) throw new IllegalStateException(" array cannnot be null ");


        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            if (arr[left] + arr[right] < target) {

                left++;
            } else if (arr[left] + arr[right] > target) {

                right--;

            } else if (arr[left] + arr[right] == target) {


                return new int[]{arr[left], arr[right]};

            }

        }
        return new int[]{};
    }

}


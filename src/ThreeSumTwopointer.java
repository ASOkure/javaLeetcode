import java.util.Arrays;

public class ThreeSumTwopointer {

    public static  void main( String []args){
        System.out.println(Arrays.toString(ThreeSum(new int[]{1, 4, 45, 6, 10, 8}, 13))); // [1, 4, 8]
        System.out.println(Arrays.toString(ThreeSum(new int[]{40, 20, 10, 3, 6, 7}, 24))); // []

    }

    static int[ ]ThreeSum( int []arr, int target){

         Arrays.sort(arr);

         for ( int i = 0; i < arr.length -2; i++){

             int left = i +1;
             int right = arr.length -1;



             while ( left < right){

                 int sum = arr[i] + arr[left] + arr[right];
                 if (sum == target){

                     return  new int[] { arr[i], arr[left], arr[right]};


                 }

                 else if( sum < target){

                     left++;

                 }
                 else{

                     right--;
                 }


             }

        }
        return new int[0];
    }
}

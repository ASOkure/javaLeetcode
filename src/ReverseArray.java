public class ReverseArray {
    public  static  void  main( String []args){
        int[] arr = {1, 2, 3, 4, 5};
        reverse(arr);
// arr should now be {5, 4, 3, 2, 1}

    }
    public static void reverse( int [] arr){

        if (arr == null ) throw new IllegalStateException(" array cannot be null ");

        int left = 0;
        int right = arr.length -1;

        while ( left < right){

            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }


    }
}

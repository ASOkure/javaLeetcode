public class Palindrome {

    public static void main(String[] args) {

        int[] a = {1, 2, 3, 2, 1};   // true
        int[] b = {1, 2, 3, 4, 5};   // false
        System.out.println(isPalindrome(a));
        System.out.println(isPalindrome(b));

    }

    public static boolean isPalindrome(int[] arr) {

        if( arr == null  ) throw new IllegalStateException( " array cannot be null ");

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            if (arr[left] == arr[right]) {


                left++;
                right--;
            } else{
                return false;
            }

        }
        return true;
    }

    boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            // 1. skip left forward while it points at a non-letter/digit
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }

            // 2. skip right backward while it points at a non-letter/digit
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }

            // 3. compare the two characters, ignoring case
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

            // 4. move both pointers inward
            left++;
            right--;
        }

        return true;
    }
}
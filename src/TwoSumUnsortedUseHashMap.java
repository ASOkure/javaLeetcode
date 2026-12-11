import java.util.HashMap;
import java.util.Map;

public class TwoSumUnsortedUseHashMap {


   public static int[]  twoSumUnsorted( int []arr, int target) {

       Map<Integer, Integer> seen = new HashMap();

       for (int i = 0; i < arr.length; i++) {

           int number = target - arr[i];

           if (seen.containsKey(number))

              return new int[]{ seen.get(number), i};
               seen.put(arr[i], i);
           }

       return new int[]{};
   }
}
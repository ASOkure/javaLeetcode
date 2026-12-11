import java.util.HashSet;

public class LongestConsecutiveSequence {


    int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {

            // only start from the beginning of a sequence
            if (!set.contains(num - 1)) {

                int current = num;
                int length = 1;

                // walk forward while the next number exists
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        return longest;
    }
}
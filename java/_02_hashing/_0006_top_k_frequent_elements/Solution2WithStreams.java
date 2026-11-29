/*
 * 0006 - Top K Frequent Elements
 * https://leetcode.com/problems/top-k-frequent-elements/
 *
 * Input: nums = [4, 5, 4, 4, 5, 6], k = 2
 * Output: [4, 5]
 *
 * Approach: Streams + Repeated Maximum Search
 */

package _02_hashing._0006_top_k_frequent_elements;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Solution2WithStreams {

    public static int[] topKFrequent(int[] nums, int k) {

        // STEP 1: Count the frequency of each number.

        Map<Integer, Long> frequencyMap = Arrays.stream(nums)
                .boxed()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        // STEP 2: Create an array to store K numbers.

        int[] result = new int[k];

        // STEP 3: Repeat K times.

        for (int i = 0; i < k; i++) {

            // STEP 4: Find the entry with the highest frequency.

            Map.Entry<Integer, Long> maxEntry =
                    frequencyMap.entrySet()
                            .stream()
                            .max(Map.Entry.comparingByValue())
                            .get();

            // STEP 5: Retrieve the number.

            int maxNumber = maxEntry.getKey();

            // STEP 6: Store the number.

            result[i] = maxNumber;

            // STEP 7: Remove the selected number.

            frequencyMap.remove(maxNumber);
        }

        // STEP 8: Return the result.

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {4, 5, 4, 4, 5, 6};
        int k = 2;

        int[] result = topKFrequent(nums, k);

        System.out.println(Arrays.toString(result));
    }
}
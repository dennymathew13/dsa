/*
 * 0006 - Top K Frequent Elements
 * https://leetcode.com/problems/top-k-frequent-elements/
 *
 * Input: nums = [4, 5, 4, 4, 5, 6], k = 2
 * Output: [4, 5]
 *
 * Approach: HashMap + Repeated Maximum Search
 */

package _02_hashing._0006_top_k_frequent_elements;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class Solution1WithoutStreams {

    public static int[] topKFrequent(int[] nums, int k) {

        // STEP 1: Count the frequency of each number.

        Map<Integer, Integer> frequencyMap = new HashMap<>();

        for (int number : nums) {
            int count = frequencyMap.getOrDefault(number, 0);
            frequencyMap.put(number, count + 1);
        }

        // STEP 2: Create an array to store K numbers.

        int[] result = new int[k];

        // STEP 3: Repeat K times.

        for (int i = 0; i < k; i++) {

            int maxFrequency = 0;
            int maxNumber = 0;

            // STEP 4: Find the highest remaining frequency.

            for (Map.Entry<Integer, Integer> entry
                    : frequencyMap.entrySet()) {

                int number = entry.getKey();
                int frequency = entry.getValue();

                if (frequency > maxFrequency) {
                    maxFrequency = frequency;
                    maxNumber = number;
                }
            }

            // STEP 5: Store the selected number.

            result[i] = maxNumber;

            // STEP 6: Remove the selected number.

            frequencyMap.remove(maxNumber);
        }

        // STEP 7: Return the result.

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {4, 5, 4, 4, 5, 6};
        int k = 2;

        int[] result = topKFrequent(nums, k);

        System.out.println(Arrays.toString(result));
    }
}
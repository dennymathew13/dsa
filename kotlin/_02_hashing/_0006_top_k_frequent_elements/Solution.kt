/*
 * 0006 - Top K Frequent Elements
 * https://leetcode.com/problems/top-k-frequent-elements/
 *
 * Given an integer array nums and an integer k,
 * return the k most frequently occurring elements.
 *
 * Input: nums = [4, 5, 4, 4, 5, 6], k = 2
 * Output: [4, 5]
 *
 * Approach: HashMap + Repeated Maximum Search
 */

fun topKFrequent(nums: IntArray, k: Int): IntArray {

    // STEP 1: Count the frequency of each number.

    val frequencyMap = HashMap<Int, Int>()

    for (number in nums) {
        val count = frequencyMap.getOrDefault(number, 0)
        frequencyMap[number] = count + 1
    }

    // STEP 2: Create an array to store K numbers.

    val result = IntArray(k)

    // STEP 3: Repeat K times.

    for (i in 0 until k) {

        var maxFrequency = 0
        var maxNumber = 0

        // STEP 4: Find the highest remaining frequency.

        for (entry in frequencyMap.entries) {

            val number = entry.key
            val frequency = entry.value

            if (frequency > maxFrequency) {
                maxFrequency = frequency
                maxNumber = number
            }
        }

        // STEP 5: Store the selected number.

        result[i] = maxNumber

        // STEP 6: Remove the selected number.

        frequencyMap.remove(maxNumber)
    }

    // STEP 7: Return the result.

    return result
}

fun main() {

    val nums = intArrayOf(4, 5, 4, 4, 5, 6)
    val k = 2

    val result = topKFrequent(nums, k)

    println(result.contentToString())
}
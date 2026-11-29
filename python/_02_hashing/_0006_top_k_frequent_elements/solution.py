"""
0006 - Top K Frequent Elements
https://leetcode.com/problems/top-k-frequent-elements/

Given an integer array nums and an integer k,
return the k most frequently occurring elements.

Input: nums = [4, 5, 4, 4, 5, 6], k = 2
Output: [4, 5]

Approach: Dictionary + Repeated Maximum Search
"""


def top_k_frequent(nums: list[int], k: int) -> list[int]:

    # STEP 1: Count the frequency of each number.

    frequency_map = {}

    for number in nums:
        count = frequency_map.get(number, 0)
        frequency_map[number] = count + 1

    # STEP 2: Create a list to store K numbers.

    result = []

    # STEP 3: Repeat K times.

    for i in range(k):

        max_frequency = 0
        max_number = 0

        # STEP 4: Find the highest remaining frequency.

        for number, frequency in frequency_map.items():

            if frequency > max_frequency:
                max_frequency = frequency
                max_number = number

        # STEP 5: Store the selected number.

        result.append(max_number)

        # STEP 6: Remove the selected number.

        del frequency_map[max_number]

    # STEP 7: Return the result.

    return result


if __name__ == "__main__":

    nums = [4, 5, 4, 4, 5, 6]
    k = 2

    result = top_k_frequent(nums, k)

    print(result)
class Solution {
    public int[] twoSum(int[] numbers, int target) {
       //sorted already 
       //bruteforce o(n) space
       //hashmap 
       /*
        loop through the array take ith value deduct from target result store it in map 
        index value : deducted value 
        if ith value present in map then ans is found 
       */

       /*
       O(1) ->  brute force no new DS can be used ie no new list or hashmap can be made
       outer loop through numbers array from 0 to numbers.length; 
       inner loop from i+1 to number.length; 
       check i!=i+1 then only move forward if true then continue 
       when found send the result 
       
       O(1) -> 2 pts left n right 
       left < right
       sum == target return [] {left+1, right+1}
       sum > target right -- 
       sum < target left ++
       */ 
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum > target) {
                right--;
            } else {
                left++;
            }
        }

        return new int[]{};
    }
}

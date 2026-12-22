// 167. Two Sum II - Input Array Is Sorted [Medium]
// https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
// Language: java | Runtime: 2 ms | Memory: 48.2 MB
// Time:  O(n) (auto-detected)
// Space: O(1) (auto-detected)
// Pattern: Two pointers
// Tags: Array, Two Pointers, Binary Search
// Synced: 2026-12-23

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i=0; int j=numbers.length-1;

        while(i<j){
            if(numbers[i]+numbers[j]==target){
                return new int[]{i+1,j+1};
            }
            else if(numbers[i]+numbers[j]>target){
                j--;
            }else{
                i++;
            }
        }

        return new int[]{-1,-1};
    }
}
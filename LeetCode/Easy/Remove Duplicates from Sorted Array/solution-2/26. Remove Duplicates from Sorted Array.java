// 26. Remove Duplicates from Sorted Array [Easy]
// https://leetcode.com/problems/remove-duplicates-from-sorted-array/
// Language: java | Runtime: 1 ms | Memory: 46.5 MB
// Time:  O(n) (auto-detected)
// Space: O(1) (auto-detected)
// Tags: Array, Two Pointers
// Synced: 2026-12-23

class Solution {
    public int removeDuplicates(int[] nums) {
        int officer=0;
        int cm=1;
        int unique=1;
        int n=nums.length-1;

        while(cm<=n){
            if(nums[cm]==nums[officer]){
                cm++;
                continue;
            }else if(nums[cm]!=nums[officer]){
                unique++;
                officer++;
                nums[officer]=nums[cm];
                cm++;
            }
        }
        return unique;
    }
}
// 88. Merge Sorted Array [Easy]
// https://leetcode.com/problems/merge-sorted-array/
// Language: java | Runtime: 0 ms | Memory: 43.2 MB
// Time:  O(n) (auto-detected)
// Space: O(1) (auto-detected)
// Tags: Array, Two Pointers, Sorting
// Synced: 2026-12-24

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=m-1;
        int j=n-1;
        int idx=m+n-1;

        while(i>=0 && j>=0){
           //ulta jaa rhe, toh biggest element ke liye filter kro
            if(nums1[i]>nums2[j]){
                nums1[idx]=nums1[i];
                i--;     
            }
            else{
                nums1[idx]=nums2[j];
                j--;
            }
            idx--;
        }

        while(j>=0){
            nums1[idx]=nums2[j];
            j--;
            idx--;
        }
    }
}
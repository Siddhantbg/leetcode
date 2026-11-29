// 76. Minimum Window Substring [Hard]
// https://leetcode.com/problems/minimum-window-substring/
// Language: java | Runtime: 3 ms | Memory: 44.8 MB
// Space: O(n) (auto-detected)
// Pattern: Sliding window
// Tags: Hash Table, String, Sliding Window
// Synced: 2026-11-29

class Solution {

    public String minWindow(String s, String t) {

        if(s.length() < t.length()){
            return "";
        }

        int[] freq = new int[128];

        for(char ch : t.toCharArray()){
            freq[ch]++;
        }

        int left = 0;
        int matched = 0;

        int start = 0;
        int minLen = Integer.MAX_VALUE;

        for(int right = 0; right < s.length(); right++){

            char r = s.charAt(right);

            if(freq[r] > 0){
                matched++;
            }

            freq[r]--;

            while(matched == t.length()){

                if(right - left + 1 < minLen){

                    minLen = right - left + 1;
                    start = left;
                }

                char l = s.charAt(left);

                freq[l]++;

                if(freq[l] > 0){
                    matched--;
                }

                left++;
            }
        }

        if(minLen == Integer.MAX_VALUE){
            return "";
        }

        return s.substring(start, start + minLen);
    }
}
// 49. Group Anagrams [Medium]
// https://leetcode.com/problems/group-anagrams/
// Language: java | Runtime: 7 ms | Memory: 48.8 MB
// Space: O(n) (auto-detected)
// Pattern: Hash map + Sorting
// Tags: Array, Hash Table, String, Sorting
// Synced: 2026-11-29

class Solution {

    public List<List<String>> groupAnagrams(String[] strs) {

        // HashMap banaya.
        // Key  -> sorted string
        // Value -> us sorted string ke saare original words
        //
        // Initially:
        // map = {}
        HashMap<String, List<String>> map = new HashMap<>();


        // Array ke har word par loop chalega
        //
        // 1st iteration -> word = "eat"
        // 2nd iteration -> word = "tea"
        // 3rd iteration -> word = "tan"
        // ...
        for(String word : strs){

            // Current word ko character array me convert kiya
            //
            // word = "eat"
            // arr = ['e','a','t']
            char[] arr = word.toCharArray();

            // Character array ko sort kar diya
            //
            // Before sort:
            // arr = ['e','a','t']
            //
            // After sort:
            // arr = ['a','e','t']
            Arrays.sort(arr);

            // Sorted char array ko fir se String bana diya
            //
            // key = "aet"
            String key = new String(arr);

            // Agar ye key pehle map me nahi hai
            //
            // map = {}
            // key = "aet"
            //
            // containsKey("aet") = false
            if(!map.containsKey(key)){

                // Nayi empty list bana ke map me store kar di
                //
                // map =
                // {
                //   "aet" -> []
                // }
                map.put(key, new ArrayList<>());
            }

            // Current original word us key wali list me add kar diya
            //
            // map =
            // {
            //   "aet" -> ["eat"]
            // }
            map.get(key).add(word);
        }

        // -----------------------------
        // Next Iteration
        // -----------------------------
        //
        // word = "tea"
        //
        // arr = ['t','e','a']
        // sort -> ['a','e','t']
        // key = "aet"
        //
        // containsKey("aet") = true
        // isliye nayi list nahi banegi
        //
        // map.get("aet").add("tea")
        //
        // map =
        // {
        //   "aet" -> ["eat","tea"]
        // }

        // -----------------------------
        // Next Iteration
        // -----------------------------
        //
        // word = "tan"
        //
        // arr = ['t','a','n']
        // sort -> ['a','n','t']
        // key = "ant"
        //
        // map =
        // {
        //   "aet" -> ["eat","tea"],
        //   "ant" -> ["tan"]
        // }

        // -----------------------------
        // Next Iteration
        // -----------------------------
        //
        // word = "ate"
        //
        // key = "aet"
        //
        // map =
        // {
        //   "aet" -> ["eat","tea","ate"],
        //   "ant" -> ["tan"]
        // }

        // -----------------------------
        // Next Iteration
        // -----------------------------
        //
        // word = "nat"
        //
        // key = "ant"
        //
        // map =
        // {
        //   "aet" -> ["eat","tea","ate"],
        //   "ant" -> ["tan","nat"]
        // }

        // -----------------------------
        // Next Iteration
        // -----------------------------
        //
        // word = "bat"
        //
        // arr -> ['b','a','t']
        // sort -> ['a','b','t']
        // key = "abt"
        //
        // Final map =
        // {
        //   "aet" -> ["eat","tea","ate"],
        //   "ant" -> ["tan","nat"],
        //   "abt" -> ["bat"]
        // }

        // map.values() sirf values return karta hai
        //
        // [
        //   ["eat","tea","ate"],
        //   ["tan","nat"],
        //   ["bat"]
        // ]
        //
        // ArrayList me convert karke return kar diya
        return new ArrayList<>(map.values());
    }
}
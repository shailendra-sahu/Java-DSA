// Problem: 217. Contains Duplicate
// URL: https://leetcode.com/problems/contains-duplicate/
// Category: Hash-Table
// Language: java



class Solution {
    public boolean containsDuplicate(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (!set.add(num)) {
                return true;
            }
        }

        return false;
    }
}

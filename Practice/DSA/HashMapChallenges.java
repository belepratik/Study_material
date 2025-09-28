package DSA;

import java.util.HashMap;

public class HashMapChallenges {
    
    /**
     * Problem 1: First Non-Repeating Character
     * Given a string, find the first non-repeating character and return its index.
     * If it doesn't exist, return -1.
     * 
     * Example:
     * Input: s = "leetcode"
     * Output: 0 (letter 'l' is the first non-repeating character)
     * 
     * Input: s = "aabbcc"
     * Output: -1 (no non-repeating character exists)
     */
    public int firstUniqueChar(String s) {
        // TODO: Implement this method
        HashMap<Character, Integer> charCount = new HashMap<>();
        for (int i =0;i<s.length();i++) {
            charCount.put(s.charAt(i), i);
        }
        for (int i = 0; i < s.length(); i++) {
            if (charCount.get(s.charAt(i)) == i) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Problem 2: Valid Anagram
     * Given two strings s and t, return true if t is an anagram of s, and false otherwise.
     * An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase,
     * using all the original letters exactly once.
     * 
     * Example:
     * Input: s = "anagram", t = "nagaram"
     * Output: true
     * 
     * Input: s = "rat", t = "car"
     * Output: false
     */
    public boolean isAnagram(String s, String t) {
        // TODO: Implement this method
        if (s.length() != t.length()) return false;
        HashMap<Character, Integer> charCount = new HashMap<>();
        int count1=0;
        int count2=0;
        HashMap<Character, Integer> charCount1 = new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(charCount.containsKey(s.charAt(i))){ 
                count1++;
            }
            else {
                charCount.put(s.charAt(i), 1);
            }
            count1++;
        }
        for(int i=0;i<t.length();i++){
            if(charCount1.containsKey(t.charAt(i))){ 
                count2++;
            }
            else{
            charCount1.put(t.charAt(i), 1);
            }
        }
        // System.out.println("Haha " + charCount);
        // System.out.println("Hehe "+ charCount1);
        if(charCount.equals(charCount1)) return true;
        return false;
    }

    /**
     * Problem 3: Subarray Sum Equals K
     * Given an array of integers nums and an integer k, return the total number of subarrays 
     * whose sum equals to k.
     * 
     * Example:
     * Input: nums = [1,1,1], k = 2
     * Output: 2 (subarrays [1,1] and [1,1])
     * 
     * Input: nums = [1,2,3], k = 3
     * Output: 2 (subarrays [1,2] and [3])
     */
    public int subarraySum(int[] nums, int k) {
        // TODO: Implement this method
        return 0;
    }

    public static void main(String[] args) {
        HashMapChallenges solution = new HashMapChallenges();
        
        // Test cases for Problem 1
        System.out.println("Problem 1 Tests:");
        System.out.println(solution.firstUniqueChar("leetcode")); // Should print 0
        System.out.println(solution.firstUniqueChar("aabbcc")); // Should print -1
        
        // Test cases for Problem 2
        System.out.println("\nProblem 2 Tests:");
        System.out.println(solution.isAnagram("anagram", "nagaram")); // Should print true
        System.out.println(solution.isAnagram("rat", "car")); // Should print false
        
        // Test cases for Problem 3
        System.out.println("\nProblem 3 Tests:");
        System.out.println(solution.subarraySum(new int[]{1,1,1}, 2)); // Should print 2
        System.out.println(solution.subarraySum(new int[]{1,2,3}, 3)); // Should print 2
    }
}

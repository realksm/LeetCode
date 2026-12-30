class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();

        for(String s : strs) {
            char[] chArray = new char[26];
            for(char c : s.toCharArray()) chArray[c - 'a']++;
            groups.computeIfAbsent(String.valueOf(chArray), key -> new ArrayList()).add(s);
        }

        return new ArrayList<>(groups.values());
    }
}

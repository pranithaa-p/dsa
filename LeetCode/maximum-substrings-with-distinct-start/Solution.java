1class Solution {
2    public int maxDistinct(String s) {
3        Set<Character> seen = new HashSet<>();
4        for (char c : s.toCharArray()) {
5            seen.add(c);
6        }
7        return seen.size();
8    }
9}
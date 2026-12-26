1class Solution {
2    public boolean isAnagram(String s, String t) {
3        if (s.length() != t.length()) return false;
4
5        HashMap<Character, Integer> map = new HashMap<>();
6
7        for (char c : s.toCharArray()) {
8            map.put(c, map.getOrDefault(c, 0) + 1);
9        }
10
11        for (char c : t.toCharArray()) {
12            if (!map.containsKey(c)) return false;
13
14            map.put(c, map.get(c) - 1);
15
16            if (map.get(c) == 0) {
17                map.remove(c);
18            }
19        }
20
21        return map.isEmpty();
22    }
23}
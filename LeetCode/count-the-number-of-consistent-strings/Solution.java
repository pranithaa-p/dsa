1class Solution {
2    public int countConsistentStrings(String allowed, String[] words) {
3        Set<Character> set = new HashSet<>();
4        for (char c : allowed.toCharArray()) {
5            set.add(c);
6        }
7
8        int count = 0;
9        for (String word : words) {
10            boolean valid = true;
11            for (char c : word.toCharArray()) {
12                if (!set.contains(c)) {
13                    valid = false;
14                    break;
15                }
16            }
17            if (valid) {
18                count++;
19            }
20        }
21        return count;
22    }
23}
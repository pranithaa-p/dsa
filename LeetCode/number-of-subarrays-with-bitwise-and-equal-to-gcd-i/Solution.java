1class Solution {
2    public long countSubarrays(int[] nums) {
3        Map<Long, Long> prev = new HashMap<>();
4        long ans=0;
5
6        for(int x: nums){
7            Map<Long, Long> curr = new HashMap<>();
8            curr.put(pack(x, x), 1L);
9
10            for(Map.Entry<Long, Long> e:prev.entrySet()){
11                long key = e.getKey();
12                long count = e.getValue();
13                int a = (int)(key>>>32);
14                int g = (int)key;
15
16                long nk = pack(a&x, gcd(g,x));
17                curr.merge(nk, e.getValue(), Long::sum);
18            }
19
20            for(Map.Entry<Long, Long> e:curr.entrySet()){
21                long key = e.getKey();
22                if((int)(key>>>32)==(int)key) ans+=e.getValue();
23            }
24                prev=curr;
25            }
26            return ans;
27            
28        }
29        int gcd(int a, int b){
30            return b==0 ? a : gcd(b, a%b);
31        }
32
33    long pack(int a, int g){
34        return (((long)a)<<32) | (g & 0xffffffffL);
35    }
36    
37}
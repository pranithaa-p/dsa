1# Write your MySQL query statement below
2
3SELECT IFNULL(
4    (SELECT num FROM MyNumbers GROUP BY num
5    HAVING COUNT(*) = 1  
6    ORDER BY num DESC
7    LIMIT 1
8),
9NULL) AS num;
10
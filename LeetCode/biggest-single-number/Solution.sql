1# Write your MySQL query statement below
2select ifnull (
3    (select num from mynumbers 
4    group by num having count(*)=1 
5    order by num desc limit 1), null
6) as num;
7
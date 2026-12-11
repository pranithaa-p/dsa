1# Write your MySQL query statement below
2select email from person group by email having count(*)>1;
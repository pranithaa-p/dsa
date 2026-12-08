1# Write your MySQL query statement below
2select user_id, count(*) as followers_count from followers 
3group by user_id order by user_id asc;
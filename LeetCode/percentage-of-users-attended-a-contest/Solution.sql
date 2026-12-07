1# Write your MySQL query statement below
2select distinct contest_id, round(count(distinct user_id)*100/(select count(*) from users), 2)
3as percentage
4from register group by contest_id
5order by percentage desc, contest_id asc;
6
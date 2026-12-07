1# Write your MySQL query statement below
2select contest_id, round(count(distinct user_id)*100/(select count(*) from users), 2)
3as percentage
4from register group by contest_id
5order by percentage desc;
6
7
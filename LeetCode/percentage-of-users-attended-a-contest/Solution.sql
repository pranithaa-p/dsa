1# Write your MySQL query statement below
2SELECT DISTINCT contest_id, 
3ROUND(COUNT( DISTINCT user_id)*100/(SELECT COUNT(*) FROM Users),2) AS percentage
4FROM Register 
5GROUP BY contest_id
6ORDER BY percentage DESC, contest_id ASC;
7
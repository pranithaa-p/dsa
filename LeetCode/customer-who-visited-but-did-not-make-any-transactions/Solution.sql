1# Write your MySQL query statement below
2SELECT v.customer_id, COUNT(*) AS count_no_trans FROM Visits v 
3LEFT JOIN Transactions t 
4ON v.visit_id = t.visit_id WHERE t.transaction_id IS NULL
5GROUP BY customer_id ORDER BY count_no_trans DESC;
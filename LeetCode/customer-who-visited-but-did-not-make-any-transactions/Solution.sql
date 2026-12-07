1# Write your MySQL query statement below
2select v.customer_id, count(*) as count_no_trans 
3from visits as v left join transactions as t
4on v.visit_id=t.visit_id where t.transaction_id is null
5group by v.customer_id;
1# Write your MySQL query statement below
2select activity_date as day, count(distinct user_id) as active_users from activity
3where activity_type in ('open_session', 'end_session', 'scroll_down', 'send_message')
4and activity_date between '2019-06-28' and '2019-07-27'
5group by day;
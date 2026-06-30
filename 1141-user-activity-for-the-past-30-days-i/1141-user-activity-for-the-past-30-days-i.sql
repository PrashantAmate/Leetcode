# Write your MySQL query statement below
select 
activity_date as day,
COUNT(DISTINCT user_id) as active_users

From Activity 
Where activity_date >= '2019-06-28' and activity_date <='2019-07-27'
Group by activity_date ;
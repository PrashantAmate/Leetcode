# Write your MySQL query statement below
select s.user_id ,IFNULL(ROUND(SUM(c.action = 'confirmed') / COUNT(c.action), 2), 0) as confirmation_rate 
From Signups s 
Left join  Confirmations c 
On s.user_id = c.user_id 
Group by s.user_id ;



# Write your MySQL query statement below
with c as (
  select user_id,
  plan_name, 
  monthly_amount, 
  event_type,
         row_number() over(partition by user_id order by event_date desc) rn
  from subscription_events
),
u as (
  Select user_id,
         min(event_date) first_date,
         max(event_date) last_date,
         max(monthly_amount) max_amt,
         sum(event_type='downgrade') dcnt
  From subscription_events
  group by user_id
)
Select u.user_id,
       c.plan_name current_plan,
       c.monthly_amount current_monthly_amount,
       u.max_amt max_historical_amount,
       datediff(u.last_date, u.first_date) days_as_subscriber
from u join c using(user_id)
where rn=1
  and c.event_type!='cancel'
  and dcnt>=1
  and c.monthly_amount < 0.5*u.max_amt
  and datediff(u.last_date, u.first_date)>=60
order by days_as_subscriber desc, user_id;
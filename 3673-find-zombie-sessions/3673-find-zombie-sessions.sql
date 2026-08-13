# Write your MySQL query statement below
with session_stats as (
    select session_id,
        user_id,
        count(case when event_type= 'scroll' then 1 end) as scroll_count,
        count(case when event_type= 'click' then 1 end) as click_count,
        count(case when event_type ='purchase' then 1 end) as purchase_count,
        min(event_timestamp) as start_time,
        max(event_timestamp) as end_time
    from app_events
    group by session_id, user_id
)
select
    session_id,
    user_id,
    timestampdiff(minute, start_time, end_time)as session_duration_minutes,
    scroll_count
from session_stats
where 
    timestampdiff(minute, start_time, end_time)>30
    and scroll_count >= 5
    and (click_count* 1.0/scroll_count)<0.20
    and purchase_count=0
order by scroll_count desc, session_id asc;
# Write your MySQL query statement below
with t as (
select user_id, reaction, count(*)as c
from reactions
group by user_id, reaction
),

t2 as (
select user_id, reaction, c,
sum(c) over(partition by user_id)as total,
max(c) over(partition by user_id) as mx
from t
)
select user_id,
reaction as dominant_reaction,
round(mx*1.0/total,2)as reaction_ratio
from t2
where c = mx
and total >= 5
and mx*1.0/total >= 0.6
order by reaction_ratio desc, 
user_id;
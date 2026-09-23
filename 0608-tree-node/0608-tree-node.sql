# Write your MySQL query statement below
Select id,
case when p_id IS null then 'Root'
when id IN (Select p_id from tree) Then 'Inner'
else 'Leaf'
END as type
from Tree
# Write your MySQL query statement below
select  e.employee_id,   e.employee_name, e.department,
    count(*)as meeting_heavy_weeks
from employees e
join (
    select   employee_id,
        date_sub(meeting_date, interval weekday(meeting_date) day)as week_start
    from meetings
    group by employee_id, week_start
    having sum(duration_hours)> 20
) m
on e.employee_id = m.employee_id
group by e.employee_id, e.employee_name, e.department
having count(*)>= 2
order by meeting_heavy_weeks desc, e.employee_name asc;
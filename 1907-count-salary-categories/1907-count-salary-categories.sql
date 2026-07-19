# Write your MySQL query statement below
SELECT 
    c.category,
    count(a.income) as accounts_count
from 
(
    select "Low Salary" as category
    union all
    select "Average Salary"
    union all
    select "High Salary"
) c
left join Accounts a
on 
    (c.category = "Low Salary" and a.income < 20000)
    or
    (c.category = "Average Salary" and a.income <= 50000 and a.income >= 20000)
    or
    (c.category = "High Salary" and a.income > 50000)
group by c.category
order by field(c.category,"High Salary","Low Salary","Average Salary");
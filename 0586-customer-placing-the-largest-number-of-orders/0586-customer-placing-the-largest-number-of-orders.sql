# Write your MySQL query statement below
Select customer_number
from Orders 
group by  customer_number
Order by COUNT(*) DESC
limit 1;
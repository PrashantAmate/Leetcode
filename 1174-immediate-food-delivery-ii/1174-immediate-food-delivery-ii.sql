# Write your MySQL query statement below
Select ROUND(SUM(if( order_date = customer_pref_delivery_date,1,0))*100/count(Distinct customer_id),2) as immediate_percentage 
from Delivery 
where (customer_id , order_date) in (
    Select Customer_id ,MIN(order_date) as first_order_date
from Delivery 
Group by customer_id);
# Write your MySQL query statement below
Select customer_id
from customer_transactions
group by customer_id
having  
    SUM(transaction_type = 'purchase') >= 3
    and  DATEDIFF(MAX(transaction_date), MIN(transaction_date)) >= 30
    and SUM(transaction_type = 'refund') * 1.0 / COUNT(*) < 0.2
Order by  customer_id;
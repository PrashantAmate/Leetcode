# Write your MySQL query statement below

Select p.product_id , 
ROUND(IFNULL(SUM(p.price*u.units)/SUM(u.units),0),2) as average_price

From Prices p

Left join UnitsSold u
On p.product_id = u.product_id
and u.purchase_date >= p.start_date
and u.purchase_date <= p.end_date
Group by p.product_id;
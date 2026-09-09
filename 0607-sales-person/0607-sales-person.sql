Select name 
from SalesPerson 
Where sales_id not in (
     Select o.sales_id
     from Orders o 
     Join Company c 
     on o.com_id = c.com_id
     where c.name = "RED"
);
# Write your MySQL query statement below
Select user_id, email
from Users
Where email REGEXP '^[A-Za-z0-9_]+@[A-Za-z]+\\.com$'
Order by user_id;

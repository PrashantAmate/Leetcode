# Write your MySQL query statement below
Select class 
from Courses
Group by class 
HAVING COUNT(student)>=5;
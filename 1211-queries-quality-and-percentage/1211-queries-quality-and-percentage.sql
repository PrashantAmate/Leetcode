# Write your MySQL query statement below
Select query_name ,
     ROUND(Avg(rating/position),2) as quality ,
     Round(AVG(IF(rating<3, 1,0))*100,2) as poor_query_percentage

From Queries
group by query_name ;
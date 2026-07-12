# Write your MySQL query statement below

Select 
 Round(
        Count(Distinct player_id) / 
        (Select Count(Distinct player_id) From Activity)
    , 2) as fraction
From Activity 
where (player_id , date_sub(event_date, Interval 1 day))in (select player_id , 
min(event_date) as first_log
from Activity 
Group by player_id);

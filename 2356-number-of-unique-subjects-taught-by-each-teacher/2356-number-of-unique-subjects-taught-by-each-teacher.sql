# Write your MySQL query statement below
Select  teacher_id,
count(distinct subject_id) as cnt 
From Teacher 
group By teacher_id;

# Write your MySQL query statement below

Select student_id ,subject ,first_score ,latest_score
from (
    Select student_id ,subject ,
    first_value(score) over(partition by student_id,subject order by exam_date) as first_score ,
    first_value(score) over(partition by student_id,subject order by exam_date desc) as latest_score ,
    row_number() over(partition by student_id,subject) as rn
    from scores
) t
where rn = 1 and latest_score > first_score
order by student_id ,subject
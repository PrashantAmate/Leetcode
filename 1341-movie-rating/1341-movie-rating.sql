# Write your MySQL query statement below
(Select name as results
From Users 
Inner Join MovieRating USING(user_id)
Group by user_id, name
Order by COUNT(*) desc, name asc
Limit 1)
UNION ALL

(Select title as results
From Movies 
Inner Join MovieRating USING(movie_id)
Where created_at like '2020-02%'
Group by movie_id, title
Order by AVG(rating) desc, title asc
Limit 1);
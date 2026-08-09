# Write your MySQL query statement below
select 
    lb.book_id,
    lb.title,
    lb.author,
    lb.genre,
    lb.publication_year,
    COUNT(br.book_id) as current_borrowers
from library_books lb
join borrowing_records br 
    on lb.book_id = br.book_id
Where br.return_date is null
Group by 
    lb.book_id, lb.title, lb.author, lb.genre, lb.publication_year, lb.total_copies
Having  COUNT(br.book_id) = lb.total_copies
Order by  
    current_borrowers desc,
    lb.title asc;
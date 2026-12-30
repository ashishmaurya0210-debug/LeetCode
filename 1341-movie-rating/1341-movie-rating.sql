# Write your MySQL query statement below
select a.name as results
from 
(
    select u.user_id , u.name , count(r.rating)
    from Users u 
    left join MovieRating r
    on u.user_id = r.user_id
    group by u.user_id , u.name
    order by count(r.rating) desc , u.name asc
    limit 1
) a

union all

select b.title as results
from 
(
    select m.title , m.movie_id , avg(r.rating)
    from Movies m
    left join MovieRating r
    on m.movie_id = r.movie_id
    where year(r.created_at) = '2020' and month(r.created_at) = '2'
    group by m.movie_id , m.title
    order by avg(r.rating) desc , m.title asc
    limit 1
) b
# Write your MySQL query statement below
select b.contest_id , round(count(b.contest_id) * 100 / (select count(*) from Users),2)as percentage
from Users a
left join Register b
on a.user_id = b.user_id     
where b.contest_id is not null
group by b.contest_id
order by percentage desc , b.contest_id asc;
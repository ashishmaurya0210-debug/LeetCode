# Write your MySQL query statement below
select round( count(distinct f.player_id) / (select count(distinct player_id) from Activity) , 2) as fraction
-- select *
from Activity a1 
join (
    select a2.player_id , min(a2.event_date) as first_login 
    from Activity a2
    group by a2.player_id
) f
on a1.player_id = f.player_id
-- and datediff(f.first_login , a1.event_date) = 1;
and datediff(a1.event_date , f.first_login) = 1;
# Write your MySQL query statement below
select a.player_id , t.first_login 
from Activity a
join (
    select player_id , min(event_date) as first_login 
    from Activity
    group by player_id
) t
on a.player_id = t.player_id
and a.event_date = t.first_login
# Write your MySQL query statement below
select round(
    count(distinct q.player_id) /(select count(distinct player_id) 
    from activity),
    2
) as fraction
from (
    select distinct a.player_id
    from activity a
    join (
        select player_id, min(event_date) as first_logged_in
        from activity
        group by player_id
    ) p
        on a.player_id = p.player_id
        and a.event_date = date_add(p.first_logged_in, interval 1 day)
) q;


-- select round(count(q.player_id) / count(distinct f.player_id) , 2) as fraction 
-- from Activity f
-- join (
--     select a.player_id , date_add(p.first_logged_in , interval 1 day) as next_day
--     from Activity a
--     join(
--         select player_id , min(event_date) as first_logged_in
--         from Activity
--         group by player_id
--     ) p
--     on a.player_id = p.player_id
--     and a.event_date = (p.first_logged_in + interval 1 day)
-- ) q
-- on f.player_id = q.player_id;
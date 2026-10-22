# Write your MySQL query statement below
select w.id
from Weather w
left join Weather v
    on datediff(w.recordDate, v.recordDate) = 1
where w.temperature > v.temperature;

-- select id
-- from Weather w
-- left join Weather v
-- on w.recordDate = v.recordDate - 1
-- where w.temperature < v.temperature;

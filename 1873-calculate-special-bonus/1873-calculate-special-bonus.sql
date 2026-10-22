# Write your MySQL query statement below
select employee_id , 
    case 
        when employee_id % 2 = 0 then 0
        when left(name , 1) = 'M' then 0
        else salary
    end as bonus
from Employees
order by employee_id
        

-- select employee_id , coalesce(salary,0) as bonus
-- from 
-- case 
--     when employee_id % 2 != 0 then salary = 0
--     when left(name , 1) = 'M' then salary = 0
-- end
-- where employee_id % 2 != 0 and left(name , 1) != 'M';
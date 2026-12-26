# Write your MySQL query statement below
select d.name as Department , e.name as Employee , e.salary
from Employee e
join (
    select departmentId , max(salary) as salary , d.name
    from Employee e
    left join Department d
    on e.departmentId = d.id
    group by departmentId 
) d 
on e.departmentId = d.departmentId
and e.salary = d.salary;
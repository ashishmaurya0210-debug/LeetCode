# Write your MySQL query statement below

select d.name as Department , e.name as Employee , e.salary as Salary
from Employee e
left join Department d
on e.departmentId = d.id
where 3 > (
    select count(distinct e2.salary)
    from Employee e2
    where e2.departmentId = e.departmentId
      and e2.salary > e.salary
);

-- In this query , i got so much problem , infact logical problem
-- select d.name , e.name as Employee ,e.salary
-- from Employee e
-- left join Department d
-- on e.departmentId = d.id
-- where e.salary = (
--     select salary 
--     from Employee
--     when salary = (
--         select distinct salary
--         from Emploee
--         group by departmentId 
--         order by salarydesc
--         limit 3;
--     )
-- )
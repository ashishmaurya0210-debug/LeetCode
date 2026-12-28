# Write your MySQL query statement below
select f.name as Department , emp1.name as Employee , emp1.salary as Salary
from Employee emp1
join (
    select max(emp2.salary) as Salary , emp2.departmentId , d.name
    from Employee emp2
    left join Department d
    on emp2.departmentId = d.id
    group by departmentId 
) f
on emp1.departmentId = f.departmentId
and emp1.salary = f.salary;
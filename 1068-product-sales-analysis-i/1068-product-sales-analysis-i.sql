# Write your MySQL query statement below
select p.product_name , s.year , s.price
from 
( 
    select product_id , year , price 
    from Sales
) s 
left join 
(
    select product_id , product_name
    from Product
) p
on s.product_id = p.product_id
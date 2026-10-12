# Write your MySQL query statement below
select s.product_id , COALESCE(t.new_price , 10) as price 
from (
    select distinct product_id
    from Products 
) s
left join(
    select a.product_id , a.new_price 
    from Products a
    join (
        select product_id , max(change_date) as last_date
        from Products
        where change_date <= '2019-08-16'
        group by product_id
    ) p
    on a.product_id = p.product_id
    and a.change_date = p.last_date
) t
on s.product_id = t.product_id;
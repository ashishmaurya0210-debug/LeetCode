# Write your MySQL query statement below
select round(count(distinct d1.customer_id) * 100 / (select count(distinct customer_id) from Delivery) , 2) as immediate_percentage
from Delivery d1
join (
    select d2.customer_id , min(d2.order_date) as first_order
    from Delivery d2
    group by d2.customer_id
) f
on d1.customer_id = f.customer_id
and datediff(d1.customer_pref_delivery_date, f.first_order) = 0;
# Write your MySQL query statement below
select round(count(distinct q.customer_id) * 100 /(select count(distinct customer_id) 
    from Delivery),
    2
) as immediate_percentage 
from (
    select d.customer_id , d.customer_pref_delivery_date 
    from Delivery d 
    join (
        select customer_id , min(order_date) as first_order
        from Delivery
        group by customer_id 
    ) p
    on d.customer_id = p.customer_id
    where d.customer_pref_delivery_date = p.first_order
) q;
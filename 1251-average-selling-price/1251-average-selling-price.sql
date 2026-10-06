# Write your MySQL query statement below
select a.product_id , round(coalesce(sum(b.units * a.price)/sum(b.units),0),2) as average_price 
from Prices a
left join UnitsSold b
on a.product_id = b.product_id
and b.purchase_date <= a.end_date      
and b.purchase_date >= a.start_date    
group by a.product_id;

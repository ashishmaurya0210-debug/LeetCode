# Write your MySQL query statement below
select p1.product_id as product1_id , p2.product_id as product2_id , (select category from ProductInfo where product_id = p1.product_id) as product1_category , (select category from ProductInfo where product_id = p2.product_id) as product2_category , count(p1.user_id) as customer_count 
from ProductPurchases p1
join ProductPurchases p2
on p1.user_id = p2.user_id
and p1.product_id  < p2.product_id  
group by p1.product_id , p2.product_id
having count(p1.user_id) >= 3
order by customer_count desc , product1_id asc , product2_id asc;
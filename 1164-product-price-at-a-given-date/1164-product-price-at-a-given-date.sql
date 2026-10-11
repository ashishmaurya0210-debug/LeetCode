# Write your MySQL query statement below
SELECT p.product_id,
       COALESCE(q.new_price, 10) AS price
FROM (
    SELECT DISTINCT product_id
    FROM Products
) p
LEFT JOIN (
    SELECT a.product_id, a.new_price
    FROM Products a
    JOIN (
        SELECT product_id, MAX(change_date) AS last_date
        FROM Products
        WHERE change_date <= '2019-08-16'
        GROUP BY product_id
    ) b
    ON a.product_id = b.product_id
    AND a.change_date = b.last_date
) q
ON p.product_id = q.product_id;
# Write your MySQL query statement below
SELECT t.request_at AS Day,
       ROUND(
           (SUM(t.status = 'cancelled_by_driver') +
            SUM(t.status = 'cancelled_by_client'))
           / COUNT(*),
           2
       ) AS `Cancellation Rate`
FROM Trips t
JOIN Users c
ON t.client_id = c.users_id
JOIN Users d
ON t.driver_id = d.users_id
WHERE t.request_at BETWEEN '2013-10-01' AND '2013-10-03'
AND c.banned = 'No'
AND d.banned = 'No'
GROUP BY t.request_at;


-- select t.request_at as Day , round( (sum(t.status = 'cancelled_by_driver ') + sum(t.status = 'cancelled_by_client '))
--      / 4count(*)
--     -- (
--         -- select count(t.driver_id)
--         -- from Trips t
--         -- join Users u
--         -- on u.users_id = t.client_id 
--         -- where t.request_at between "2013-10-01" and "2013-10-03" and u.banned = 'No'
--         -- group by t.request_at
--     -- )
-- , 
-- 2) as `Cancellation Rate`
-- from Trips t
-- join Users c
-- on t.client_id = c.users_id
-- join Users d
-- on t.driver_id = d.users_id
-- where t.request_at between '2013-10-01' and '2013-10-03'
-- and c.banned = 'No'
-- and d.banned = 'No'
-- group by t.request_at;


-- -- from Trips t
-- -- join Users u
-- -- on u.users_id = t.client_id 
-- -- where t.request_at between "2013-10-01" and "2013-10-03" and u.banned = 'No' and u
-- -- group by t.request_at;
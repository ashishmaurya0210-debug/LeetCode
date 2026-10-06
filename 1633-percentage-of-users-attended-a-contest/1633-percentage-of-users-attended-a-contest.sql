SELECT 
    b.contest_id,
    ROUND(
        COUNT(b.user_id) * 100.0 / (SELECT COUNT(*) FROM Users),
        2
    ) AS percentage
FROM Users a
LEFT JOIN Register b
    ON a.user_id = b.user_id
WHERE b.contest_id IS NOT NULL
GROUP BY b.contest_id
ORDER BY percentage DESC, b.contest_id ASC;
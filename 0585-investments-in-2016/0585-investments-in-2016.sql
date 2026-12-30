SELECT ROUND(SUM(i3.tiv_2016), 2) AS tiv_2016
FROM Insurance i3
JOIN (
    SELECT DISTINCT i1.pid
    FROM Insurance i1
    JOIN Insurance i2
    ON i1.tiv_2015 = i2.tiv_2015
    AND i1.pid != i2.pid
) f
ON i3.pid = f.pid
WHERE (i3.lat, i3.lon) IN (
    SELECT lat, lon
    FROM Insurance
    GROUP BY lat, lon
    HAVING COUNT(*) = 1
);
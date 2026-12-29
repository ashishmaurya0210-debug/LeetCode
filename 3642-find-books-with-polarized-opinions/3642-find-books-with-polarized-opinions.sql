SELECT b.book_id,
       b.title,
       b.author,
       b.genre,
       b.pages,
       r.highest_rating - r.lowest_rating AS rating_spread,
       ROUND(r.extreme_rating / r.total_sessions, 2) AS polarization_score
FROM books b
JOIN (
    SELECT book_id,
           MAX(session_rating) AS highest_rating,
           MIN(session_rating) AS lowest_rating,
           SUM(session_rating <= 2) +
           SUM(session_rating >= 4) AS extreme_rating,
           COUNT(session_id) AS total_sessions
    FROM reading_sessions
    GROUP BY book_id
    HAVING COUNT(session_id) >= 5
       AND MAX(session_rating) >= 4
       AND MIN(session_rating) <= 2
) r
ON b.book_id = r.book_id
WHERE r.extreme_rating >= 0.6 * r.total_sessions
ORDER BY polarization_score DESC, b.title DESC;
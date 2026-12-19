# Write your MySQL query statement below
# DATEDIFF function that find difference between 2 dates.

SELECT w.id AS Id 
FROM Weather w
JOIN Weather w2
WHERE DATEDIFF(w.recordDate , w2.recordDate) = 1
AND w.temperature > w2.temperature;
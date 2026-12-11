# Write your MySQL query statement below
SELECT name as Customers
FROM Customers LEFT JOIN Orders ON Customers.Id = Orders.customerId
Where Orders.customerId IS NULL;

1# Write your MySQL query statement below
2select eu.unique_id, e.name from employeeuni as eu right join employees as e on eu.id=e.id;
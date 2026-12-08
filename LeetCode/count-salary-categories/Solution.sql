1# Write your MySQL query statement below
2SELECT 'Low Salary' category, COUNT(*) AS accounts_count
3FROM Accounts WHERE income<20000 
4
5UNION ALL
6
7SELECT 'Average Salary' category, COUNT(*) AS accounts_count
8FROM Accounts WHERE income>=20000 AND income<=50000 
9
10UNION ALL
11
12SELECT 'High Salary' category, COUNT(*) AS accounts_count
13FROM Accounts WHERE income>50000;
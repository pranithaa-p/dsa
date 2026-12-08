1# Write your MySQL query statement below
2SELECT x,y,z,
3CASE
4    WHEN x+y>z AND y+z>x AND x+z>y
5    THEN 'Yes'
6    ELSE 'No'
7END AS triangle
8FROM Triangle;
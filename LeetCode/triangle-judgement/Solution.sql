1# Write your MySQL query statement below
2select x, y, z, case
3    when x+y>z and y+z>x and z+x>y then 'Yes'
4    else 'No'
5end as triangle
6from triangle;
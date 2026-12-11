1select employee_id, department_id
2from employee where primary_flag = 'Y'
3or employee_id in (
4    select employee_id from employee group by employee_id having count(*)=1
5);
6
7#method 2 using subquery
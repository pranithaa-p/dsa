1select employee_id, department_id
2from employee group by employee_id having count(*)=1
3
4union
5
6select employee_id, department_id
7from employee where primary_flag = 'Y';
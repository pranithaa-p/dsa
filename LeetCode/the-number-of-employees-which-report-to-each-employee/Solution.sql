1select e1.employee_id, e1.name, count(*) as reports_count, 
2round(avg(e2.age)) as average_age
3from employees e1 join employees e2 on e1.employee_id = e2.reports_to
4group by e2.reports_to order by e2.employee_id;
5
6#e1 is manager
7#e2 is employee reporting
1select name from employee where id in (
2    select managerid from employee
3    where managerid is not null
4    group by managerid having count(*)>=5
5);
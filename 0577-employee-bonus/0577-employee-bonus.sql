# Write your MySQL query statement 
select name,bonus
from Employee 
left join bonus 
on Employee.empId=Bonus.empId
where bonus < 1000 OR bonus IS NULL;

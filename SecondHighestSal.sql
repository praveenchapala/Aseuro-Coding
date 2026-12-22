select max(salary) as SecondHighestSalary 
from Employee where salary<(select max(salary) from Employee); 
-- // it returns null when there is no second highest 
-- salary 

  
SELECT DISTINCT salary AS SecondHighestSalary
FROM Employee
ORDER BY salary DESC
LIMIT 1 OFFSET 1;

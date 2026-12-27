-- Write your query below
Select employee_id,
    case 
        WHEN employee_id %2 = 1 AND name not like 'M%' THEN salary
        Else 0
    END AS bonus
from employees
order by employee_id;
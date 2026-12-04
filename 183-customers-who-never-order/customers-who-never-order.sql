Select name as customers
from Customers C
left join orders o
on c.id=o.customerId
where o.customerId is Null
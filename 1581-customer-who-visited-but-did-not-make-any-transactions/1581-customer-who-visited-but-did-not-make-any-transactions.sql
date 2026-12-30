# Write your MySQL query statement below

select customer_id,count(v.visit_id) AS count_no_trans
from visits v
left join transactions t
on v.visit_id = t.visit_id
where t.transaction_id IS NULL
group by customer_id;

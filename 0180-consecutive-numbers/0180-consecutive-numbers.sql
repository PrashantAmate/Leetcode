# Write your MySQL query statement below
  Select Distinct l1.num as ConsecutiveNums
  From Logs l1
  Join Logs l2 on L1.id = l2.id -1
  join Logs l3 on l2.id = l3.id -1
  where l1.num= l2.num
   and l2.num = l3.num;
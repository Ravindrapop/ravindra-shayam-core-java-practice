--Normal SQL Query
Select max(salary) as secondHighestsalary
	from Eployee where <(select max(salary) from Employee);
	
--Using DENSE_RANK()----
	select salary
		from( select salary,
		DENSE_RANK over(order by salary desc) as rnk
			 from employee;
			) temp
				where rnk=2;
	--Find Highest Salary Department-wise
	select *
		from( 
			emp_name,emp_sal, DENSE_RANK over(
				partition by dep_id order by sal desc) as rnk
				from employee;
		) temp
		where rnk=1;
--Find Employees Whose Salary Is Greater Than Their Department Average
select *
	from(
		emp_name,sal,dep_id AVG(sal)
		over(partion by dept_id) as avgSal
		 from employee;
		 )t
		 where sal>avgSal;
	)
	
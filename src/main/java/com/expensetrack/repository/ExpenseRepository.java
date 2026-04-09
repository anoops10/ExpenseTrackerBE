package com.expensetrack.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

//import com.expensetrack.dto.ExpenseResponseDTO;
import com.expensetrack.pojo.Expense;
import com.expensetrack.pojo.User;
@EnableJpaRepositories
public interface ExpenseRepository extends JpaRepository<Expense, Integer> {

	@Query("select e from Expense as e where e.user.uId= :uId")
	List<Expense> findByUId(int uId);
	

}

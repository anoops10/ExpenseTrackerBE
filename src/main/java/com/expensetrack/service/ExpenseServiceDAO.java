package com.expensetrack.service;

import java.util.List;

import com.expensetrack.dto.AddExpenseDTO;
import com.expensetrack.dto.ExpenseResponseDTO;

public interface ExpenseServiceDAO {

	ExpenseResponseDTO addExp(AddExpenseDTO exp, int uId);
	ExpenseResponseDTO updateExp(int expId, AddExpenseDTO exp);
	ExpenseResponseDTO findById(int expId);
	List<ExpenseResponseDTO> findByUId(int uId);
	void deleteExpense(int expId);
}

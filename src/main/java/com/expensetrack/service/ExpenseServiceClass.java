package com.expensetrack.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.expensetrack.dto.AddExpenseDTO;
import com.expensetrack.dto.AddUserDTO;
import com.expensetrack.dto.ExpenseResponseDTO;
import com.expensetrack.dto.UserResponseDTO;
import com.expensetrack.pojo.Expense;
import com.expensetrack.pojo.User;
import com.expensetrack.repository.ExpenseRepository;
import com.expensetrack.repository.UserRepository;

@Service
public class ExpenseServiceClass implements ExpenseServiceDAO {

	private final ExpenseRepository repo;
	private final UserRepository uRepo;
	
	
	public ExpenseServiceClass(ExpenseRepository repo, UserRepository uRepo) {
		super();
		this.repo = repo;
		this.uRepo = uRepo;
	}

	@Override
	public ExpenseResponseDTO addExp(AddExpenseDTO newExp, int uId) {
		Expense exp = mapToEntity(newExp, uId);
		Expense savedExp = repo.save(exp);
		return mapToDTO(savedExp);
	}

	@Override
	public ExpenseResponseDTO updateExp(int expId, AddExpenseDTO expDTO) {
		Expense exp = repo.findById(expId)
							.orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Expense data not found"));
		exp.setAmount(expDTO.getAmount());
		exp.setDate(expDTO.getDate());
		exp.setDescription(expDTO.getDescription());
		exp.setExpName(expDTO.getExpName());
		Expense updatedExp = repo.save(exp);
		return mapToDTO(updatedExp);
	}

	@Override
	public List<ExpenseResponseDTO> findByUId(int uId) {
		List<Expense> expList= repo.findByUId(uId);
		List<ExpenseResponseDTO> responseList = new ArrayList<>();
		if(expList.size()!=0) {
		for(Expense list:expList) {
			responseList.add(mapToDTO(list));
		}}else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Expenses not added yet");
		}
		return responseList;
	}

	@Override
	public ExpenseResponseDTO findById(int expId) {
		Expense exp = repo.findById(expId)
				.orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Expense data not found"));
		return mapToDTO(exp);
	}
	
	@Override
	public void deleteExpense(int expId) {
		repo.deleteById(expId);
	}
	
	public Expense mapToEntity(AddExpenseDTO newExp, int uId) {
		Expense exp= new Expense();
		User user = uRepo.findById(uId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User data not found"));
		exp.setAmount(newExp.getAmount());
		exp.setDate(newExp.getDate());
		exp.setDescription(newExp.getDescription());
		exp.setExpName(newExp.getExpName());
		exp.setUser(user);
		return exp;
	}
	
	public ExpenseResponseDTO mapToDTO(Expense exp) {
		ExpenseResponseDTO expDTO= new ExpenseResponseDTO();
		expDTO.setAmount(exp.getAmount());
		expDTO.setDate(exp.getDate());
		expDTO.setExpId(exp.getExpId());
		expDTO.setExpName(exp.getExpName());
		expDTO.setDescription(exp.getDescription());
		return expDTO;
	}

	

}

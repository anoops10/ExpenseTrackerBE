package com.expensetrack.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.expensetrack.dto.AddExpenseDTO;
import com.expensetrack.dto.ExpenseResponseDTO;
import com.expensetrack.service.ExpenseServiceClass;

@CrossOrigin("*")
@RestController
@RequestMapping("/expense")
public class ExpenseController {

	private final ExpenseServiceClass service;

	public ExpenseController(ExpenseServiceClass service) {
		super();
		this.service = service;
	}
	
	@PostMapping("/addexpense")
	public ExpenseResponseDTO addExpense(@RequestParam int uId, @RequestBody AddExpenseDTO dto) {
		return service.addExp(dto, uId);
	}
	
	@PutMapping("/update")
	public ExpenseResponseDTO updateExpense(@RequestParam int expId, @RequestBody AddExpenseDTO dto) {
		return service.updateExp(expId, dto);
	}
	
	@GetMapping("/findbyid")
	public ExpenseResponseDTO getById(@RequestParam int expId) {
		return service.findById(expId);
	}
	
	@GetMapping("/findall")
	public List<ExpenseResponseDTO> findAll(@RequestParam int uId){
		return service.findByUId(uId);	
	}
	
	@DeleteMapping("/delete")
	public void delete(@RequestParam int expId) {
		service.deleteExpense(expId);
	}
	
}

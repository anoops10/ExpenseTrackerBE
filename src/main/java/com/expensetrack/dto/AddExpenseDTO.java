package com.expensetrack.dto;

import java.time.LocalDate;

import com.expensetrack.pojo.User;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class AddExpenseDTO {
	
	@NotBlank
	private String expName;
	@NotNull
	@Positive
	private double amount;
	@NotNull
	private LocalDate date;
	@NotNull
	private String description;
	public String getExpName() {
		return expName;
	}
	public void setExpName(String expName) {
		this.expName = expName;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
}

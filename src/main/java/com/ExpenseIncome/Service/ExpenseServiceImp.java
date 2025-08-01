package com.ExpenseIncome.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ExpenseIncome.DTO.ExpenseDTO;
import com.ExpenseIncome.Entity.Expense;
import com.ExpenseIncome.Repository.ExpenseRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ExpenseServiceImp implements ExpenseService{
	
	@Autowired  
	ExpenseRepository expenseRepository;
	
	@Override
	public Expense createpost(ExpenseDTO expensedto) {
		return saveOrUpdateExpense(new Expense(),expensedto);
	}
	
	private Expense saveOrUpdateExpense(Expense expense, ExpenseDTO expensedto) {
		expense.setTitle(expensedto.getTitle());
		expense.setDate(expensedto.getDate());
		expense.setAmount(expensedto.getAmount());
		expense.setCategory(expensedto.getCategory());
		expense.setDescription(expensedto.getDescription());
		
		return expenseRepository.save(expense);
	}

	@Override
	public List<Expense> getAllexpense() {
		return expenseRepository.findAll();
	}

	@Override
	public Expense getbyid(Long id) {
		return expenseRepository.findById(id)
				.orElseThrow(()->new EntityNotFoundException("Expense is not present with id:" +id));
	}

	@Override
	public Expense updateExpense(ExpenseDTO expensedto, Long id) {
		Expense expense = getbyid(id);
		expense.setTitle(expensedto.getTitle());
		expense.setDescription(expensedto.getDescription());
		expense.setCategory(expensedto.getCategory());
		expense.setDate(expensedto.getDate());
		expense.setAmount(expensedto.getAmount());
		return expenseRepository.save(expense);
	}

	@Override
	public String deleteExpense(Long id) {
		expenseRepository.deleteById(id);
		return "Successfully delete the record";
	}

}

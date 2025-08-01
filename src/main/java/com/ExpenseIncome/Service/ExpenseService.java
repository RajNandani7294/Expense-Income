package com.ExpenseIncome.Service;

import java.util.List;

import com.ExpenseIncome.DTO.ExpenseDTO;
import com.ExpenseIncome.Entity.Expense;

public interface ExpenseService {
  
	public Expense createpost(ExpenseDTO expensedto);
	
	public List<Expense>getAllexpense();
	
	public Expense getbyid(Long id);
	
	public Expense updateExpense(ExpenseDTO expensedto, Long id);
	
	public String deleteExpense(Long id);
}

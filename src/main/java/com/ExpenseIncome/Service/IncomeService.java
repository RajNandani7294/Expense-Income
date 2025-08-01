package com.ExpenseIncome.Service;

import java.util.List;

import com.ExpenseIncome.DTO.IncomeDTO;
import com.ExpenseIncome.Entity.Income;


public interface IncomeService {
 
	public Income createpost(IncomeDTO incomedto);
	
	public List<Income>getAllincome();
	
	public Income getbyid(long id);
	
	public Income UpdateIncome(IncomeDTO incomedto, long id);
	
	public String deleteincome(Long id);
}

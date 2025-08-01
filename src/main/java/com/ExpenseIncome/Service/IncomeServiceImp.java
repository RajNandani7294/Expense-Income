package com.ExpenseIncome.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ExpenseIncome.DTO.ExpenseDTO;
import com.ExpenseIncome.DTO.IncomeDTO;
import com.ExpenseIncome.Entity.Expense;
import com.ExpenseIncome.Entity.Income;
import com.ExpenseIncome.Repository.IncomeRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class IncomeServiceImp implements IncomeService{
	
	@Autowired
	IncomeRepository incomerepository;

	@Override
	public Income createpost(IncomeDTO incomedto) {

		return saveOrUpdateIncome(new Income(), incomedto);
	}
	private Income saveOrUpdateIncome(Income income, IncomeDTO incomedto) {
		income.setTitle(incomedto.getTitle());
		income.setDate(incomedto.getDate());
		income.setAmount(incomedto.getAmount());
		income.setCategory(incomedto.getCategory());
		income.setDescription(incomedto.getDescription());
		
		return incomerepository.save(income);
	}

	@Override
	public List<Income> getAllincome() {
		return incomerepository.findAll();
	}

	@Override
	public Income getbyid(long id) {
		return incomerepository.findById(id)
				.orElseThrow(()->new EntityNotFoundException("Income is not present with id:" +id));
	}

	@Override
	public Income UpdateIncome(IncomeDTO incomedto, long id) {
		Income income = getbyid(id);
		income.setTitle(incomedto.getTitle());
		income.setCategory(incomedto.getCategory());
		income.setDescription(incomedto.getDescription());
		income.setAmount(incomedto.getAmount());
		income.setDate(incomedto.getDate());
		return incomerepository.save(income);
	}

	@Override
	public String deleteincome(Long id) {
		incomerepository.deleteById(id);
		return "Successfully delete record";
	}

}

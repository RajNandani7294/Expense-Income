package com.ExpenseIncome.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ExpenseIncome.Entity.Income;

public interface IncomeRepository extends JpaRepository<Income, Long>{
   	
}

package com.ExpenseIncome.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ExpenseIncome.Entity.Expense;

public interface ExpenseRepository  extends JpaRepository<Expense, Long>{

}

package com.ExpenseIncome.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ExpenseIncome.DTO.ExpenseDTO;
import com.ExpenseIncome.Entity.Expense;
import com.ExpenseIncome.Service.ExpenseService;

@RestController
@RequestMapping("/api")
public class ExpenseController {
  
	@Autowired
	ExpenseService expenseService;
	
	@PostMapping("/create")
	public ResponseEntity<Expense>createexpense(@RequestBody ExpenseDTO expensedto){
		return ResponseEntity.ok(expenseService.createpost(expensedto));
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Expense>>getall(){
		return ResponseEntity.ok(expenseService.getAllexpense());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Expense>getbyid(@PathVariable Long id){
		return ResponseEntity.ok(expenseService.getbyid(id));
	}
	@PutMapping("/{id}")
	public ResponseEntity<Expense>updateincome(@RequestBody ExpenseDTO expensedto, Long id){
		return ResponseEntity.ok(expenseService.updateExpense(expensedto, id));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteexpense(@PathVariable Long id) {
		return ResponseEntity.ok(expenseService.deleteExpense(id));
	}
}

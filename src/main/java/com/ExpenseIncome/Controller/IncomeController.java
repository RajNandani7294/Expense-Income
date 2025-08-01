package com.ExpenseIncome.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ExpenseIncome.DTO.IncomeDTO;
import com.ExpenseIncome.Entity.Income;
import com.ExpenseIncome.Service.IncomeService;

@RestController
@RequestMapping("/api/income")
public class IncomeController {
  
	@Autowired
	IncomeService incomeservice;
	
	@PostMapping("/")
	public ResponseEntity<Income>createpost(@RequestBody IncomeDTO incomedto){
		return ResponseEntity.ok(incomeservice.createpost(incomedto));
	}
	
	@GetMapping()
	public ResponseEntity<List<Income>>getallincome(){
		return ResponseEntity.ok(incomeservice.getAllincome());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Income>getbyid(@PathVariable Long id){
		return ResponseEntity.ok(incomeservice.getbyid(id));
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Income>updateincome(@RequestBody IncomeDTO incomedto, Long id){
		return ResponseEntity.ok(incomeservice.UpdateIncome(incomedto, id));
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteexpense(@PathVariable Long id) {
		return ResponseEntity.ok(incomeservice.deleteincome(id));
	}
}

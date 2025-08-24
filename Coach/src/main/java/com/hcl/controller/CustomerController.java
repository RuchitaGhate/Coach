package com.hcl.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.model.Coach;
import com.hcl.model.Customer;
import com.hcl.repository.CoachRepository;
import com.hcl.repository.CustomerRepository;

@RestController
@RequestMapping("api/customer")
public class CustomerController {
	private final CustomerRepository custRepo;
	private final CoachRepository coachRepo;
	public CustomerController(CustomerRepository custRepo, CoachRepository coachRepo) {
		super();
		this.custRepo = custRepo;
		this.coachRepo = coachRepo;
	}
	
	@PostMapping
	public ResponseEntity<Customer> createCustomer(@RequestBody Map<String, Object> payload){
		int height = (int) payload.get("height");
		int weight = (int) payload.get("weight");
		Integer coachId = (Integer)payload.get("coach_id");
		
		Coach coach = coachRepo.findById(coachId)
				.orElseThrow(()-> new RuntimeException("coach not found"));
		
		Customer customer = new Customer();
		customer.setHeight(height);
		customer.setWeight(weight);
		customer.setCoach(coach);
		
		Customer savedCustomer = custRepo.save(customer);
		return ResponseEntity.status(201).body(savedCustomer);
	}
	
	
	
	@GetMapping
	public ResponseEntity<List<Customer>> getAllCustomer(){
		List<Customer> customers = custRepo.findAll()
				.stream()
				.sorted((a,b)-> a.getId().compareTo(b.getId()))
				.toList();
		return ResponseEntity.ok(customers);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Customer> getBuId(@PathVariable int id){
		return custRepo.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

}

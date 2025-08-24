package com.hcl.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.model.Coach;
import com.hcl.repository.CoachRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/coach")
public class CoachController {
	
	private final CoachRepository coachRepository ;

	public CoachController(CoachRepository coachRepository) {
		super();
		this.coachRepository = coachRepository;
	}
	
	@PostMapping
	public ResponseEntity<Coach> createCoach(@RequestBody Coach coach){
		Coach savedCoach = coachRepository.save(coach);
		return ResponseEntity.status(201).body(savedCoach);
	}
	
	@GetMapping
	public ResponseEntity<List<Coach>> getAllCoach(){
		List<Coach> coach = coachRepository.findAll()
				.stream()
				.sorted((a,b) -> a.getId().compareTo(b.getId()))
				.toList();
		return ResponseEntity.ok(coach);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Coach> getCoachById(@RequestParam int id){
		return coachRepository.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	
	
	
	
	
	

}

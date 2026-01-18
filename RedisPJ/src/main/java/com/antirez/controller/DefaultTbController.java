package com.antirez.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.antirez.entity.DefaultTB;
import com.antirez.service.DefaultTbService;

@RestController
@RequestMapping("/home")
public class DefaultTbController {
	
	private final DefaultTbService defaultTbService;
	
	public DefaultTbController(DefaultTbService defaultTbService) {
		this.defaultTbService = defaultTbService;
	}

	@GetMapping("/serverCheck")
	public ResponseEntity<Void> serverCheck(){
		return ResponseEntity.ok().build();
	}
	
	@PostMapping("/create")
    public DefaultTB create(@RequestBody DefaultTB user) {
        return defaultTbService.save(user);
    }

    @GetMapping("get/{id}")
    public DefaultTB get(@PathVariable String id) {
        return defaultTbService.findById(id)
                .orElseThrow(() -> new RuntimeException("Object not found"));
    }

    @GetMapping("/getAll")
    public Iterable<DefaultTB> getAll() {
        return defaultTbService.findAll();
    }

    @PutMapping("/{id}")
    public DefaultTB update(@PathVariable String id, @RequestBody DefaultTB defaultTB) {
    	defaultTB.setId(id);
        return defaultTbService.save(defaultTB);
    }

    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable String id) {
    	defaultTbService.delete(id);
    }
	
}

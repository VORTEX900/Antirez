package com.antirez.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.antirez.entity.DefaultTB;
import com.antirez.repository.DefaultTbRepository;

@Service
public class DefaultTbService {

	private final DefaultTbRepository defaultTbRepository;
	
	public DefaultTbService(DefaultTbRepository defaultTbRepository) {
		this.defaultTbRepository = defaultTbRepository;
	}
	
	public DefaultTB save(DefaultTB obj) {
		return defaultTbRepository.save(obj);
	}
	
	public Optional<DefaultTB> findById(String id) {
		return defaultTbRepository.findById(id);
	}

	public Iterable<DefaultTB> findAll() {
		return defaultTbRepository.findAll();
	}

	public void delete(String id) {
		defaultTbRepository.deleteById(id);
	}
	
}

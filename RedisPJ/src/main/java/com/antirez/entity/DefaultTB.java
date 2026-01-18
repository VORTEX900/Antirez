package com.antirez.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@RedisHash("DefaultTB")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DefaultTB {

	@Id
	private String id;
	
	private String description;
	
}

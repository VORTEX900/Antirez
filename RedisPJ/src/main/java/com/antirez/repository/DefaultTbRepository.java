package com.antirez.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.antirez.entity.DefaultTB;

@Repository
public interface DefaultTbRepository extends CrudRepository<DefaultTB, String>{

}

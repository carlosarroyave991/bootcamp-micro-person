package com.bootcamp.micro.person.infraestructure.adapters.r2dbc.repository;

import com.bootcamp.micro.person.infraestructure.adapters.r2dbc.entity.PersonEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface PersonRepository extends ReactiveCrudRepository<PersonEntity, Long> {
    Mono<PersonEntity> findById(Long id);
    Mono<PersonEntity> findByEmail(String email);
}

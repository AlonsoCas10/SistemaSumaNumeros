package com.ejemplosuma.demo.repository;
import com.ejemplosuma.demo.model.Operacion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperacionRepository extends JpaRepository<Operacion, Long> {

}
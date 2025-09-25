package com.mx.ApiRestBancomer.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;


import com.mx.ApiRestBancomer.model.Clientes;




//spring data nos prorporciona 2 repositorios
//1--JpaRepository--- Metodos del crud y la paginacion 
//2-- CrudRepository---Metodos del crud



@Service
public interface ClientesDao extends JpaRepository<Clientes,Integer> {

	//inyeccion de dependencias --- instancia de clases
//@Autowired me permite tener un mejor control de los objetos que se 
	//inicializan
	
	
	
}

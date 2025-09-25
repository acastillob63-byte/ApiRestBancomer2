package com.mx.ApiRestBancomer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestBancomer.model.Clientes;
import com.mx.ApiRestBancomer.service.ClientesServImp;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping(path = "ClientesWebService")

public class ClientesWebService {

	// @RestController nos permite marcar como controlador de solicitudes y se
			// utiliza para crear servicios restfull--web service de tipo rest --- JSON

			// @RequestMapping se utiliza para asignar solicitudes web y poder formar
			// nuestros recursos

			// @CrossOrigin es por seguridad para que nuestra aplicaion no sea bloquedo por
			// el navegador
	//inyeccion de dependencia
	
	@Autowired
	ClientesServImp clientesServImp;
	
	//peticion get,post,,put para probar el metodo que ya realizamos
	//FORMAR URL estos utilizado el protocolo http
	//URL:urlServidorLocal/pathClase/pathMetodo
	
	//http://localhost:9000/ClientesWebService/mostrar
	@GetMapping(path="mostrar")
	public List<Clientes> mostrarRegistros(){
		return clientesServImp.mostrar();
		
	}
	//@RequestBody sirve para convertir JSON a objeto 
	
	//http://localhost:9000/ClientesWebService/guardar
	@PostMapping(path= "guardar")
	public ResponseEntity<?>guardar(@RequestBody Clientes cliente){
		try {
			
         boolean response =clientesServImp.guardar(cliente);
			if(response==true)
				return new ResponseEntity<String>("ya existe ese numero de cliente no se guardo" ,HttpStatus.OK);
			else
				return new ResponseEntity<Clientes>(cliente,HttpStatus.CREATED);
			
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al guardar"+e.getMessage() ,HttpStatus.OK);
			// TODO: handle exception
		}
		
		}
	
	//http://localhost:9000/ClientesWebService/buscar
	@PostMapping(path="buscar")
	public Clientes buscarXid(@RequestBody Clientes cliente) {
		return clientesServImp.buscarXid(cliente.getIdCliente());
	}
	
	//http://localhost:9000/ClientesWebService/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?>editar(@RequestBody Clientes cliente){
		 try {
			 boolean response = clientesServImp.editar(cliente);
			if(response==false)
				return new ResponseEntity<String>("ese registro no existe para editar",HttpStatus.OK);
			else
				return new ResponseEntity<Clientes>(cliente,HttpStatus.CREATED);
		} catch (Exception e) {
			
			return new ResponseEntity<String>("Error al editar"+e.getMessage(),HttpStatus.OK);
			// TODO: handle exception
		}
	}
	
	//http://localhost:9000/ClientesWebService/eliminar
	@PostMapping(path = "eliminar")
	public ResponseEntity<String>eliminar(@RequestBody Clientes cliente){
		
		try {
			boolean response = clientesServImp.eliminar(cliente.getIdCliente());
			
			if(response==false)
				return new ResponseEntity<String>("no existe el registro a eliminar",HttpStatus.OK);
			else
				return new ResponseEntity<String>("Eliminado correctamente",HttpStatus.OK);
		} catch (Exception e) {
			return new ResponseEntity<String>("Error al eliminar",HttpStatus.OK);
			// TODO: handle exception
		}
		
	}
}
	


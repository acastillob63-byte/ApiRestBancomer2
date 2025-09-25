package com.mx.ApiRestBancomer.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.mx.ApiRestBancomer.dao.ClientesDao;
import com.mx.ApiRestBancomer.model.Clientes;

@Service
public class ClientesServImp {
	
	
	//inyeccion de dependencias 
	
	///instacia de clase 
	
	//@Autowired mejor control de de los objetos que se inicializan
	
	@Autowired 
	ClientesDao clientesDao;
	
	
	
	@Transactional(readOnly = true) //para indicarle que no  haga cambios a la base de datos
	public List<Clientes> mostrar(){
		List<Clientes> listaNueva = clientesDao.findAll();
	
		return listaNueva;
	}

	//para realizar las funcionalidades  que les pidan enspring 
	//1--metodos de los repositorios
	//2---agregar metodos bajo los resortes de los repositorios
	///3--desarrolla la logica
	//4--agregar las querys nativas 
	
	//validar que el numero de cliente no se repita, 
	
	@Transactional
	public boolean guardar(Clientes cliente) {
		
		//algoritmo
		//1--ciclo para recorrer lista de los registros bd
		//2--condional 
		//3--bandera
		
		//== este se utiliza para comparar la lista de los registros primitivos
		//.equlas este se utiliza para comparar cadenas y tambien para comparar tipos de datos primitivos que estasn parseados
		
		boolean bandera = false;
		
		for(Clientes c: clientesDao.findAll()) {
			if (c.getNumCliente().equals(cliente.getNumCliente())) {
			bandera=true;
			break;
			}
			
		}
		
		if(bandera==false)
			clientesDao.save(cliente);
		return bandera;
	}

	@Transactional(readOnly = true)
	public Clientes buscarXid(Integer idCliente) {
		Clientes clienteEnco = clientesDao.findById(idCliente).orElse(null);
		
		return clienteEnco;
	}
	
	//validaciones que el idCliente exista
		@Transactional
		public boolean editar(Clientes cliente) {
			Clientes clienteEnco = clientesDao.findById(cliente.getIdCliente()).orElse(null);
			
			if(clienteEnco != null) {
				clientesDao.save(cliente);
				return true;
			} else
				return false;
		}
		//VALIDACIONES QUE EL IDCLIENTE EXISTA
		@Transactional
		public boolean eliminar(Integer idCliente) {
			Clientes clienteEncontrad = buscarXid(idCliente);
			if(clienteEncontrad != null) {
				clientesDao.deleteById(idCliente);
				return true;
			} else
				return false;
		}
	}

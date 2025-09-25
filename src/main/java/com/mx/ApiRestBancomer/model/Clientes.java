package com.mx.ApiRestBancomer.model;
import jakarta.persistence.Entity;
import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;


//mapear la tabla

/*CREATE TABLE CLIENTES_BBVA (
ID_CLIENTE NUMBER PRIMARY KEY,
NUM_CLIENTE NUMBER NOT NULL,
NOMBRE VARCHAR2(90) NOT NULL,
APP VARCHAR2(90) NOT NULL,
APM VARCHAR2(90),
FECHA_NACIMIENTO DATE NOT NULL
);*/



//estereotipos o anotaciones --- para aceder a la funcionalidad de las dependencias 
//spring data


@Entity
@Table(name="CLIENTES_BBVA")
@Data




public class Clientes {
	//Los campos de la tabla
		// las variables  tipo primitivos de preferencia parsearlos ---para que cuando le 
		//envie un valor nulo no les marque error 
		
		
		//@GenerateValue--- solo se agrega cuando la llave primaria es 
		// autoincrementable
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name= "ID_CLIENTE", columnDefinition = "NUMBER", nullable = false)
	private Integer idCliente;
	
	
	@Column(name= "NUM_CLIENTE", columnDefinition = "NUMBER", nullable = false)
	private Integer numCliente;
	
	@Column(name= "NOMBRE", columnDefinition = "VARCHAR2(90)", nullable = false)
	private String nombre;
	
	@Column(name= "APP", columnDefinition = "VARCHAR2(90)", nullable = false)
	private String app;
	
	@Column(name= "APM", columnDefinition = "VARCHAR2(90)", nullable = false)
	private String apm;
	
	
	@Column(name= "FECHA_NACIMIENTO", columnDefinition = "DATE", nullable = false)
	private Date  fechaNacimiento;
	
	
	
	
	
	
}

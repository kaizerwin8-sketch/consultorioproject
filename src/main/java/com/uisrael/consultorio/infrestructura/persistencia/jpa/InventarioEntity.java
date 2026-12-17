package com.uisrael.consultorio.infrestructura.persistencia.jpa;

import java.io.Serializable;
import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
@Getter@Setter
@Entity
@Table

public class InventarioEntity  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private int id_inventario;
	private String lote;
	private int catidad;
	private Date fecha_vencimiento;
	

}

package com.uisrael.consultorio.infrestructura.persistencia.jpa;

import java.io.Serializable;
import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter //genera getter y seter sin ser redundante
@Entity //para que jpa sepa que esto va a la base
@Table //para generar las filas de la base

public class PedidoEntity implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private int id_pedido;
	private Date fecha;
	private String estado;
	private Double total;
	
	
}

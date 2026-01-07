package sise.sullca.entity;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "inqulinos")
public class Inquilino implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id_inquilino;
	
	@Column
	private String nombre_apellido;
	
	@Column
	private LocalDate fecha_nacimiento;
	
	@Column
	private String dni;
	
	@Column
	private Integer telefono;

	public Inquilino() {
		// TODO Auto-generated constructor stub
	}

	public Inquilino(Integer id_inquilino, String nombre_apellido, LocalDate fecha_nacimiento, String dni,
			Integer telefono) {
		this.id_inquilino = id_inquilino;
		this.nombre_apellido = nombre_apellido;
		this.fecha_nacimiento = fecha_nacimiento;
		this.dni = dni;
		this.telefono = telefono;
	}

	public Integer getId_inquilino() {
		return id_inquilino;
	}

	public void setId_inquilino(Integer id_inquilino) {
		this.id_inquilino = id_inquilino;
	}

	public String getNombre_apellido() {
		return nombre_apellido;
	}

	public void setNombre_apellido(String nombre_apellido) {
		this.nombre_apellido = nombre_apellido;
	}

	public LocalDate getFecha_nacimiento() {
		return fecha_nacimiento;
	}

	public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
		this.fecha_nacimiento = fecha_nacimiento;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public Integer getTelefono() {
		return telefono;
	}

	public void setTelefono(Integer telefono) {
		this.telefono = telefono;
	}

	@Override
	public String toString() {
		return "Inquilino [id_inquilino=" + id_inquilino + ", nombre_apellido=" + nombre_apellido + ", fecha_nacimiento="
				+ fecha_nacimiento + ", dni=" + dni + ", telefono=" + telefono + "]";
	}
	

}

package sise.sullca.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "alquileres")
public class Alquiler implements Serializable 
{
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id_alquiler;
	
	@Column(nullable = false)
	private LocalDateTime fecha_inicio;
	
	@Column(nullable = false)
	private LocalDateTime fecha_final;
	
	@Column(nullable = false)
	private BigDecimal importe_mensual;
	
	@Column(nullable = false)
	private BigDecimal fianza;

	public Alquiler() {
		// TODO Auto-generated constructor stub
	}

	public Alquiler(Integer id_alquiler, LocalDateTime fecha_inicio, LocalDateTime fecha_final,
			BigDecimal importe_mensual, BigDecimal fianza) {
		this.id_alquiler = id_alquiler;
		this.fecha_inicio = fecha_inicio;
		this.fecha_final = fecha_final;
		this.importe_mensual = importe_mensual;
		this.fianza = fianza;
	}

	public Integer getId_alquiler() {
		return id_alquiler;
	}

	public void setId_alquiler(Integer id_alquiler) {
		this.id_alquiler = id_alquiler;
	}

	public LocalDateTime getFecha_inicio() {
		return fecha_inicio;
	}

	public void setFecha_inicio(LocalDateTime fecha_inicio) {
		this.fecha_inicio = fecha_inicio;
	}

	public LocalDateTime getFecha_final() {
		return fecha_final;
	}

	public void setFecha_final(LocalDateTime fecha_final) {
		this.fecha_final = fecha_final;
	}

	public BigDecimal getImporte_mensual() {
		return importe_mensual;
	}

	public void setImporte_mensual(BigDecimal importe_mensual) {
		this.importe_mensual = importe_mensual;
	}

	public BigDecimal getFianza() {
		return fianza;
	}

	public void setFianza(BigDecimal fianza) {
		this.fianza = fianza;
	}

	@Override
	public String toString() {
		return "Alquiler [id_alquiler=" + id_alquiler + ", fecha_inicio=" + fecha_inicio + ", fecha_final="
				+ fecha_final + ", importe_mensual=" + importe_mensual + ", fianza=" + fianza + "]";
	}
	

}

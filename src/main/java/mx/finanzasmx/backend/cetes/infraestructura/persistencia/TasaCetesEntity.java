package mx.finanzasmx.backend.cetes.infraestructura.persistencia;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Entidad JPA de la tabla tasa_cetes (migración V1). */
@Entity
@Table(name = "tasa_cetes")
class TasaCetesEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "plazo_dias", nullable = false)
	private short plazoDias;

	@Column(name = "fecha_subasta", nullable = false)
	private LocalDate fechaSubasta;

	@Column(name = "tasa", nullable = false, precision = 7, scale = 4)
	private BigDecimal tasa;

	/** Lo asigna la base de datos (DEFAULT now()). */
	@Column(name = "creado_en", nullable = false, insertable = false, updatable = false)
	private OffsetDateTime creadoEn;

	protected TasaCetesEntity() {
		// requerido por JPA
	}

	TasaCetesEntity(short plazoDias, LocalDate fechaSubasta, BigDecimal tasa) {
		this.plazoDias = plazoDias;
		this.fechaSubasta = fechaSubasta;
		this.tasa = tasa;
	}

	short getPlazoDias() {
		return plazoDias;
	}

	LocalDate getFechaSubasta() {
		return fechaSubasta;
	}

	BigDecimal getTasa() {
		return tasa;
	}

}

package mx.finanzasmx.backend.cetes.dominio;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Tasa de rendimiento anual (en porcentaje) de CETES para un plazo,
 * según la subasta de una fecha. La tasa se normaliza a 4 decimales,
 * igual que en la base de datos.
 */
public record TasaCetes(Plazo plazo, LocalDate fechaSubasta, BigDecimal tasa) {

	public static final int DECIMALES = 4;

	public TasaCetes {
		Objects.requireNonNull(plazo, "plazo");
		Objects.requireNonNull(fechaSubasta, "fechaSubasta");
		Objects.requireNonNull(tasa, "tasa");
		if (tasa.signum() < 0) {
			throw new IllegalArgumentException("La tasa no puede ser negativa: " + tasa);
		}
		tasa = tasa.setScale(DECIMALES, RoundingMode.HALF_UP);
	}

}

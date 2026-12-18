package mx.finanzasmx.backend.cetes.dominio;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class TasaCetesTest {

	private static final LocalDate FECHA = LocalDate.of(2026, 12, 17);

	@Test
	void rechazaUnaTasaNegativa() {
		assertThatThrownBy(() -> new TasaCetes(Plazo.DIAS_28, FECHA, new BigDecimal("-0.01")))
				.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	void rechazaValoresNulos() {
		assertThatThrownBy(() -> new TasaCetes(null, FECHA, BigDecimal.ONE)).isInstanceOf(NullPointerException.class);
		assertThatThrownBy(() -> new TasaCetes(Plazo.DIAS_28, null, BigDecimal.ONE)).isInstanceOf(NullPointerException.class);
		assertThatThrownBy(() -> new TasaCetes(Plazo.DIAS_28, FECHA, null)).isInstanceOf(NullPointerException.class);
	}

	@Test
	void normalizaLaTasaACuatroDecimales() {
		TasaCetes tasa = new TasaCetes(Plazo.DIAS_28, FECHA, new BigDecimal("6.21"));
		assertThat(tasa.tasa()).isEqualTo(new BigDecimal("6.2100"));
	}

	@Test
	void convierteDiasEnPlazo() {
		assertThat(Plazo.deDias(28)).isEqualTo(Plazo.DIAS_28);
		assertThat(Plazo.deDias(364)).isEqualTo(Plazo.DIAS_364);
		assertThatThrownBy(() -> Plazo.deDias(30)).isInstanceOf(IllegalArgumentException.class);
	}

}

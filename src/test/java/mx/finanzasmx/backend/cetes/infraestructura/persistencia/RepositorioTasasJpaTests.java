package mx.finanzasmx.backend.cetes.infraestructura.persistencia;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import mx.finanzasmx.backend.TestcontainersConfiguration;
import mx.finanzasmx.backend.cetes.aplicacion.puertos.RepositorioTasas;
import mx.finanzasmx.backend.cetes.dominio.Plazo;
import mx.finanzasmx.backend.cetes.dominio.TasaCetes;

/** Prueba el adaptador JPA contra un PostgreSQL 17 real (Testcontainers). Cada prueba se revierte al terminar. */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional
class RepositorioTasasJpaTests {

	@Autowired
	RepositorioTasas repositorio;

	@Test
	void guardaYLeeUnaTasa() {
		TasaCetes tasa = new TasaCetes(Plazo.DIAS_28, LocalDate.of(2026, 12, 17), new BigDecimal("6.21"));

		assertThat(repositorio.guardarSiNoExiste(tasa)).isTrue();

		assertThat(repositorio.buscarUltima(Plazo.DIAS_28)).contains(tasa);
	}

	@Test
	void noDuplicaLaMismaTasa() {
		TasaCetes tasa = new TasaCetes(Plazo.DIAS_91, LocalDate.of(2026, 12, 17), new BigDecimal("6.47"));

		assertThat(repositorio.guardarSiNoExiste(tasa)).isTrue();
		assertThat(repositorio.guardarSiNoExiste(tasa)).isFalse();
	}

	@Test
	void buscarUltimaDevuelveLaFechaMasReciente() {
		repositorio.guardarSiNoExiste(new TasaCetes(Plazo.DIAS_364, LocalDate.of(2026, 11, 12), new BigDecimal("6.95")));
		TasaCetes reciente = new TasaCetes(Plazo.DIAS_364, LocalDate.of(2026, 12, 10), new BigDecimal("6.88"));
		repositorio.guardarSiNoExiste(reciente);

		assertThat(repositorio.buscarUltima(Plazo.DIAS_364)).contains(reciente);
		assertThat(repositorio.buscarUltima(Plazo.DIAS_182)).isEmpty();
	}

}

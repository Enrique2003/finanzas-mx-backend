package mx.finanzasmx.backend.compartido.banxico;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Prueba contra la API REAL de Banxico. Solo corre si existe BANXICO_TOKEN;
 * en otra máquina o en CI se omite. No toca la base de datos.
 */
@SpringBootTest(classes = BanxicoSieClientApiRealTests.Config.class,
		properties = "banxico.sie.token=${BANXICO_TOKEN}")
@EnabledIfEnvironmentVariable(named = "BANXICO_TOKEN", matches = ".+")
class BanxicoSieClientApiRealTests {

	@Configuration(proxyBeanMethods = false)
	@Import(BanxicoClientConfig.class)
	@EnableConfigurationProperties(BanxicoProperties.class)
	static class Config {
	}

	@Autowired
	BanxicoSieClient client;

	@ParameterizedTest
	@ValueSource(strings = { "SF43936", "SF43939", "SF43942", "SF43945" })
	void obtieneElDatoOportunoDeCadaSerieDeCetes(String idSerie) {
		RespuestaSie respuesta = client.datoOportuno(idSerie);

		assertThat(respuesta.bmx().series()).hasSize(1);
		RespuestaSie.Serie serie = respuesta.bmx().series().getFirst();
		assertThat(serie.idSerie()).isEqualTo(idSerie);
		assertThat(serie.datos()).isNotEmpty();

		RespuestaSie.Dato dato = serie.datos().getFirst();
		System.out.printf(">>> %s -> %s -> %s (%s)%n", idSerie, serie.titulo(), dato.dato(), dato.fecha());
	}

}

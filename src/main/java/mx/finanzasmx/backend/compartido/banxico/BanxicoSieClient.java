package mx.finanzasmx.backend.compartido.banxico;

import java.time.LocalDate;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * Cliente declarativo de la API SIE de Banxico.
 * Spring genera la implementación (HTTP Service Client).
 */
@HttpExchange(accept = "application/json")
public interface BanxicoSieClient {

	/** Último dato publicado de una serie (ej. la tasa de CETES de la subasta más reciente). */
	@GetExchange("/series/{idSerie}/datos/oportuno")
	RespuestaSie datoOportuno(@PathVariable String idSerie);

	/** Datos de una serie entre dos fechas (para el histórico). Formato de fecha: yyyy-MM-dd. */
	@GetExchange("/series/{idSerie}/datos/{inicio}/{fin}")
	RespuestaSie datosEnRango(@PathVariable String idSerie,
			@PathVariable LocalDate inicio, @PathVariable LocalDate fin);

}

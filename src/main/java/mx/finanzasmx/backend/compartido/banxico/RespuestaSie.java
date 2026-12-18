package mx.finanzasmx.backend.compartido.banxico;

import java.util.List;

/**
 * Respuesta de la API SIE de Banxico, tal como llega.
 * Fecha (dd/MM/yyyy) y dato se conservan como texto; la conversión
 * a tipos de dominio la hace el adaptador de cada módulo.
 */
public record RespuestaSie(Bmx bmx) {

	public record Bmx(List<Serie> series) {
	}

	public record Serie(String idSerie, String titulo, List<Dato> datos) {
	}

	public record Dato(String fecha, String dato) {
	}

}

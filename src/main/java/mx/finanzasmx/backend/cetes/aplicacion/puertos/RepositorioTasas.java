package mx.finanzasmx.backend.cetes.aplicacion.puertos;

import java.util.Optional;

import mx.finanzasmx.backend.cetes.dominio.Plazo;
import mx.finanzasmx.backend.cetes.dominio.TasaCetes;

/** Puerto de salida: lo que el negocio necesita para guardar y leer tasas de CETES. */
public interface RepositorioTasas {

	/** Guarda la tasa si no existía ya para ese plazo y fecha. Devuelve true si la guardó. */
	boolean guardarSiNoExiste(TasaCetes tasa);

	/** La tasa más reciente de un plazo. */
	Optional<TasaCetes> buscarUltima(Plazo plazo);

}

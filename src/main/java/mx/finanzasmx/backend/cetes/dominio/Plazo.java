package mx.finanzasmx.backend.cetes.dominio;

/** Plazos en los que Banxico subasta CETES. */
public enum Plazo {

	DIAS_28(28), DIAS_91(91), DIAS_182(182), DIAS_364(364);

	private final int dias;

	Plazo(int dias) {
		this.dias = dias;
	}

	public int dias() {
		return dias;
	}

	public static Plazo deDias(int dias) {
		for (Plazo plazo : values()) {
			if (plazo.dias == dias) {
				return plazo;
			}
		}
		throw new IllegalArgumentException("Plazo de CETES no válido: " + dias);
	}

}

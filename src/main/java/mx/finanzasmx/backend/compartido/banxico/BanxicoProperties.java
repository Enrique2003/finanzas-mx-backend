package mx.finanzasmx.backend.compartido.banxico;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * Configuración de acceso a la API SIE de Banxico.
 * El token se toma de la variable de entorno BANXICO_TOKEN.
 */
@Validated
@ConfigurationProperties(prefix = "banxico.sie")
public record BanxicoProperties(
		@NotBlank String baseUrl,
		@NotBlank String token) {
}

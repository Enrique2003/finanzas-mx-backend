package mx.finanzasmx.backend.compartido.banxico;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.ImportHttpServices;

/**
 * Registra el cliente de Banxico y le asigna la URL base y el header
 * Bmx-Token a todas sus peticiones, tomados de {@link BanxicoProperties}.
 */
@Configuration(proxyBeanMethods = false)
@ImportHttpServices(group = "banxico", types = BanxicoSieClient.class)
class BanxicoClientConfig {

	@Bean
	RestClientHttpServiceGroupConfigurer banxicoConfigurer(BanxicoProperties props) {
		return groups -> groups.filterByName("banxico").forEachClient((group, builder) ->
				builder.baseUrl(props.baseUrl())
						.defaultHeader("Bmx-Token", props.token()));
	}

}

package mx.finanzasmx.backend;

import org.springframework.boot.SpringApplication;

public class TestFinanzasMxBackendApplication {

	public static void main(String[] args) {
		SpringApplication.from(FinanzasMxBackendApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

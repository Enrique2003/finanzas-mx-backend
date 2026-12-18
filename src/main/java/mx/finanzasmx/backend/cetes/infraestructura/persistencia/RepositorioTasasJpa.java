package mx.finanzasmx.backend.cetes.infraestructura.persistencia;

import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import mx.finanzasmx.backend.cetes.aplicacion.puertos.RepositorioTasas;
import mx.finanzasmx.backend.cetes.dominio.Plazo;
import mx.finanzasmx.backend.cetes.dominio.TasaCetes;

/** Adaptador: implementa el puerto RepositorioTasas con JPA y PostgreSQL. */
@Repository
class RepositorioTasasJpa implements RepositorioTasas {

	private final TasaCetesJpaRepository jpa;

	RepositorioTasasJpa(TasaCetesJpaRepository jpa) {
		this.jpa = jpa;
	}

	@Override
	@Transactional
	public boolean guardarSiNoExiste(TasaCetes tasa) {
		short dias = (short) tasa.plazo().dias();
		if (jpa.existsByPlazoDiasAndFechaSubasta(dias, tasa.fechaSubasta())) {
			return false;
		}
		jpa.save(new TasaCetesEntity(dias, tasa.fechaSubasta(), tasa.tasa()));
		return true;
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<TasaCetes> buscarUltima(Plazo plazo) {
		return jpa.findFirstByPlazoDiasOrderByFechaSubastaDesc((short) plazo.dias())
				.map(RepositorioTasasJpa::aDominio);
	}

	private static TasaCetes aDominio(TasaCetesEntity entidad) {
		return new TasaCetes(Plazo.deDias(entidad.getPlazoDias()), entidad.getFechaSubasta(), entidad.getTasa());
	}

}

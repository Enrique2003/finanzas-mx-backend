package mx.finanzasmx.backend.cetes.infraestructura.persistencia;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

interface TasaCetesJpaRepository extends JpaRepository<TasaCetesEntity, Long> {

	boolean existsByPlazoDiasAndFechaSubasta(short plazoDias, LocalDate fechaSubasta);

	Optional<TasaCetesEntity> findFirstByPlazoDiasOrderByFechaSubastaDesc(short plazoDias);

}

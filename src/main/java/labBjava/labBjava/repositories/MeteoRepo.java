package labBjava.labBjava.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.query.Param;
import org.springframework.format.annotation.DateTimeFormat;
import labBjava.labBjava.data.Location;
import labBjava.labBjava.data.Meteo;
import java.util.Date;

@RepositoryRestResource(path = "meteo", collectionResourceRel = "meteo")
public interface MeteoRepo extends JpaRepository<Meteo, Long> {

    // Nowsze lub równe dacie + konkretna lokalizacja, wyniki stronicowane
    Page<Meteo> findByDateGreaterThanEqualAndLocation(
            @Param("date") @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
            @Param("location") Location location,
            Pageable pageable
    );
}

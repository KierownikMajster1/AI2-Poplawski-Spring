package labBjava.labBjava.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.repository.query.Param;
import labBjava.labBjava.data.Location;

import java.util.Optional;

@RepositoryRestResource(path = "locations", collectionResourceRel = "locations")
public interface LocationRepo extends JpaRepository<Location, Long> {

    // Wyszukiwanie lokalizacji wg kraju (stronicowane)
    Page<Location> findByCountryIgnoreCase(@Param("country") String country, Pageable pageable);

    // Znajdowanie pojedynczej lokalizacji wg nazwy miasta
    Optional<Location> findByCityIgnoreCase(@Param("city") String city);
}


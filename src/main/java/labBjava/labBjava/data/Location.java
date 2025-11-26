package labBjava.labBjava.data;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "locations")
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Np. "Poland"
    @Column(nullable = false)
    private String country;

    // Np. "Warsaw"
    @Column(nullable = false, unique = true)
    private String city;

    // Relacja 1:N z Meteo
    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Meteo> meteoData = new HashSet<>();

    public Location() {
    }

    public Location(String country, String city) {
        this.country = country;
        this.city = city;
    }

    // gettery / settery

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Set<Meteo> getMeteoData() {
        return meteoData;
    }

    public void setMeteoData(Set<Meteo> meteoData) {
        this.meteoData = meteoData;
    }

    public void addMeteo(Meteo meteo) {
        meteoData.add(meteo);
        meteo.setLocation(this);
    }

    public void removeMeteo(Meteo meteo) {
        meteoData.remove(meteo);
        meteo.setLocation(null);
    }
}

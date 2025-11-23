package lab;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/people")
public class RESTKontroler {

    private final PeopleService peopleService;

    public RESTKontroler(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    // GET /api/people
    @GetMapping
    public List<Person> getPeople() {
        return peopleService.getAllPeople();
    }

    // GET /api/people/{index}
    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index) {
        try {
            return ResponseEntity.ok(peopleService.getPerson(index));
        } catch (IndexOutOfBoundsException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/people
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        peopleService.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    // PUT /api/people/{index}
    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index,
                                               @RequestBody Person person) {
        try {
            peopleService.setPerson(index, person);
            return ResponseEntity.ok(person);
        } catch (IndexOutOfBoundsException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/people/{index}
    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index) {
        try {
            peopleService.deletePerson(index);
            return ResponseEntity.noContent().build();
        } catch (IndexOutOfBoundsException ex) {
            return ResponseEntity.notFound().build();
        }
    }
}

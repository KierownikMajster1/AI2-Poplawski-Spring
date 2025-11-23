package lab;

import java.util.List;
import java.util.ArrayList;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

@Service
public class PeopleService {
    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Janek", "Doe"));
        people.add(new Person("Jerzy", "Epsztyński"));
    }

    public Person getPerson(int index) {return people.get(index);}
    public void addPerson(Person person) {people.add(person);}
    public void setPerson(int index, Person person) {people.set(index, person);}
    public void deletePerson(int index) {people.remove(index);}
    public List<Person> getAllPeople() {return people;}
    public void setPeople(List<Person> people) {this.people = people;}

}

package lab;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class Kontroler {

    private final PeopleService peopleService;

    public Kontroler(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    @GetMapping("/")
    public String listPeople(Model model) {
        model.addAttribute("people", peopleService.getAllPeople());
        return "people";          
    }

    @GetMapping("/person/{index}")
    public String showPerson(@PathVariable int index, Model model) {
        Person person = peopleService.getPerson(index);
        model.addAttribute("person", person);
        model.addAttribute("index", index);
        return "person";          
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "add-person";      
    }

    @PostMapping("/add")
    public String addPerson(@ModelAttribute Person person) {
        peopleService.addPerson(person);
        return "redirect:/";
    }
}

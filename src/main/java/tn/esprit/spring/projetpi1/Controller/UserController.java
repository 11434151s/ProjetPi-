package tn.esprit.spring.projetpi1.Controller;

import tn.esprit.spring.projetpi1.Entites.User;
import tn.esprit.spring.projetpi1.Repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    // CREATE
    @PostMapping
    public User add(@RequestBody User u) {
        return repo.save(u);
    }

    // READ ALL
    @GetMapping
    public List<User> all() {
        return repo.findAll();
    }

    // READ ONE BY ID
    @GetMapping("/{id}")
    public User getById(@PathVariable String id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }


    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "User deleted with id: " + id;
        } else {
            return "User not found with id: " + id;
        }
    }
}

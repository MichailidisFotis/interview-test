package com.example.backend.components.Users;

import com.example.backend.helpers.ValidationGroups;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(
        origins = "http://localhost:4200",
        allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE , RequestMethod.PATCH, RequestMethod.PUT}
)
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserRepository userRepository;

    @GetMapping({"", "/"})
    public ResponseEntity<Object> getAll() {

        return userRepository.getAll();
    }

    @PostMapping({"", "/"})
    public ResponseEntity<Object> create(@RequestBody @Valid User user) {
        return userRepository.create(user);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Object> getById(@PathVariable String id) {
        return userRepository.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> delete(@PathVariable String id) {
        return userRepository.delete(id);
    }


}
package com.example.backend.components.WorkAddresses;


import com.example.backend.components.Users.User;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@CrossOrigin(
        origins = "http://localhost:4200",
        allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE , RequestMethod.PATCH, RequestMethod.PUT}
)
@RestController
@RequestMapping("/work-addresses")
public class WorkAddressController {

    @Autowired
    WorkAddressRepository workAddressRepository;


    @PostMapping({"", "/"})
    public ResponseEntity<Object> create(@RequestBody @Valid List<WorkAddress> workAddresses) {
        return workAddressRepository.create(workAddresses);
    }


}

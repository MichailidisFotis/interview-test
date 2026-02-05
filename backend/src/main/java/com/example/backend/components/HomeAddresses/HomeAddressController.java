package com.example.backend.components.HomeAddresses;

import com.example.backend.components.WorkAddresses.WorkAddress;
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
@RequestMapping("/home-addresses")
public class HomeAddressController {

    @Autowired
    HomeAddressRepository homeAddressRepository;

    @PostMapping({"", "/"})
    public ResponseEntity<Object> create(@RequestBody @Valid List<HomeAddress> homeAddresses) {

        System.out.print(homeAddresses);

        return homeAddressRepository.create(homeAddresses);
    }


}

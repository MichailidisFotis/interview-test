package com.example.backend.components.HomeAddresses;

import com.example.backend.components.WorkAddresses.WorkAddress;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface HomeAddressRepository {

    ResponseEntity<Object> create(List<HomeAddress> homeAddress);
}

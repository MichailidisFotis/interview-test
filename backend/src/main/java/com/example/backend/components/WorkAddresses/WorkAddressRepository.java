package com.example.backend.components.WorkAddresses;

import org.springframework.http.ResponseEntity;

import java.util.List;

public interface WorkAddressRepository {

    ResponseEntity<Object> create(List<WorkAddress> workAddress);
}

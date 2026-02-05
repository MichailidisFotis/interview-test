package com.example.backend.components.WorkAddresses;

import com.example.backend.components.HomeAddresses.HomeAddress;
import com.example.backend.helpers.ResponseHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
public class WorkAddressService implements WorkAddressRepository {


    @Autowired
    JdbcTemplate jdbcTemplate;


    @Override
    public ResponseEntity<Object> create(List<WorkAddress> workAddresses) {
        String checkExistance = "Select * from work_addresses where ROAD=? AND NUMBER=? AND CITY=?";
        List <String> workAddressIds =  new ArrayList<>();
        for(WorkAddress address : workAddresses){
            UUID randomUuid = UUID.randomUUID();

            address.setID(randomUuid.toString());

            List<WorkAddress> workAddresses1 = jdbcTemplate.query(checkExistance,
                    new PreparedStatementSetter() {
                        public void setValues(PreparedStatement ps) throws SQLException {
                            ps.setString(1, address.getRoad());
                            ps.setInt(2, address.getNumber());
                            ps.setString(3, address.getCity());
                        }
                    },
                    new BeanPropertyRowMapper<WorkAddress>(WorkAddress.class));


            if (!workAddresses1.isEmpty()) {
                workAddressIds.add(workAddresses1.get(0).getID());
                continue;
            }


            jdbcTemplate.update("INSERT INTO WORK_ADDRESSES(ID , ROAD , CITY , NUMBER) VALUES (?,?,?,?)", address.getID()
                    ,address.getRoad(), address.getCity() , address.getNumber());

            workAddressIds.add(address.getID());

        }


        return ResponseHandler.responseBuilder("Work Addresses Created!!", HttpStatus.CREATED, workAddressIds, true);

    }
}

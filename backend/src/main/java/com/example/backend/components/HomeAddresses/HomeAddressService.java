package com.example.backend.components.HomeAddresses;

import com.example.backend.components.WorkAddresses.WorkAddress;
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
public class HomeAddressService implements HomeAddressRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;


    @Override
    public ResponseEntity<Object> create(List<HomeAddress> homeAddresses) {

        System.out.println(homeAddresses);

        String checkExistance = "Select * from home_addresses where ROAD=? AND NUMBER=? AND CITY=?";
        List <String> homeAddressIds =  new ArrayList<>();
        for(HomeAddress address : homeAddresses){
            UUID randomUuid = UUID.randomUUID();

            address.setID(randomUuid.toString());

            List<HomeAddress> homeAddresses1 = jdbcTemplate.query(checkExistance,
                    new PreparedStatementSetter() {
                        public void setValues(PreparedStatement ps) throws SQLException {
                            ps.setString(1, address.getRoad());
                            ps.setInt(2, address.getNumber());
                            ps.setString(3, address.getCity());
                        }
                    },
                    new BeanPropertyRowMapper<HomeAddress>(HomeAddress.class));


            if (!homeAddresses1.isEmpty()) {
                homeAddressIds.add(homeAddresses1.get(0).getID());
                continue;
            }


            jdbcTemplate.update("INSERT INTO HOME_ADDRESSES(ID , ROAD , CITY , NUMBER) VALUES (?,?,?,?)", address.getID()
                    ,address.getRoad(), address.getCity() , address.getNumber());

            homeAddressIds.add(address.getID());

        }


        return ResponseHandler.responseBuilder("Home Addresses Created!!", HttpStatus.CREATED, homeAddressIds, true);

    }





}

package com.example.backend.components.Users;

import com.example.backend.components.HomeAddresses.HomeAddress;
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
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@Repository
public class UserService implements UserRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public ResponseEntity<Object> getAll() {

        List<User> users = jdbcTemplate.query("SELECT * FROM users", new BeanPropertyRowMapper<User>(User.class));

        return ResponseHandler.responseBuilder("Users retrieved", HttpStatus.OK, users, true);


    }


    @Override
    public ResponseEntity<Object> create(User user) {

        System.out.print("In create");

        String insertQuery = "insert into users(id, name, surname, gender , Birthdate ) values (?,?,?,?,?)";
        String insertHomeAddressesQuery = "insert into users_home_addresses(user_id, home_address_id) values (?,?)";
        String insertWorkAddressesQuery = "insert into users_work_addresses(user_id, work_address_id) values (?,?)";

        //List<String> homeAddresses =  new ArrayList<>(user.getHomeAddresses());
        //List<String> workAddresses =  new ArrayList<>(user.getWorkAddresses());


        UUID randomUuid = UUID.randomUUID();

        user.setID(randomUuid.toString());

        jdbcTemplate.update(insertQuery, user.getID(), user.getName(), user.getSurname(), user.getGender(), user.getBirthdate());

//        if(user.getHomeAddresses().size()>0) {
        for (String id : user.getHomeAddresses())
            jdbcTemplate.update(insertHomeAddressesQuery, user.getID(), id);
//        }

//        if(user.getWorkAddresses().size()>0) {
        for (String id : user.getWorkAddresses())
            jdbcTemplate.update(insertWorkAddressesQuery, user.getID(), id);
//        }
        return ResponseHandler.responseBuilder("User Created!!", HttpStatus.CREATED, user, true);
    }


    @Override
    public ResponseEntity<Object> delete(String Id) {
        List<User> users = jdbcTemplate.query("SELECT * FROM users WHERE id = ?",
                new PreparedStatementSetter() {
                    public void setValues(PreparedStatement ps) throws SQLException {
                        ps.setString(1, Id);
                    }
                },
                new BeanPropertyRowMapper<User>(User.class));

        if (users.isEmpty())
            return ResponseHandler.responseBuilder("User not found", HttpStatus.NOT_FOUND, null, true);


        jdbcTemplate.update("DELETE FROM users_work_addresses WHERE user_id=? ", users.get(0).getID());
        jdbcTemplate.update("DELETE FROM users_home_addresses WHERE user_id=? ", users.get(0).getID());
        jdbcTemplate.update("DELETE FROM Users WHERE id=? ", users.get(0).getID());

        return ResponseHandler.responseBuilder("User Deleted", HttpStatus.OK, null, true);
    }

    @Override
    public ResponseEntity<Object> getById(String Id) {

        HashMap<String, Object> userResponse = new HashMap<>();

        List<User> users = jdbcTemplate.query("SELECT * FROM users WHERE id = ?",
                new PreparedStatementSetter() {
                    public void setValues(PreparedStatement ps) throws SQLException {
                        ps.setString(1, Id);
                    }
                },
                new BeanPropertyRowMapper<User>(User.class));

        if (users.isEmpty())
            return ResponseHandler.responseBuilder("User not found", HttpStatus.NOT_FOUND, null, true);


        String user_id = users.get(0).getID();


        List<WorkAddress> workAddresses = jdbcTemplate.query("SELECT work_addresses.ID as Id , work_addresses.ROAD AS Road  , work_addresses.CITY AS City , work_addresses.NUMBER AS Number FROM users_work_addresses inner join users on users_work_addresses.USER_ID  = users.id " +
                        " inner join work_addresses on work_addresses.id =  users_work_addresses.work_address_id  WHERE user_id = ?",
                new PreparedStatementSetter() {
                    public void setValues(PreparedStatement ps) throws SQLException {
                        ps.setString(1, user_id);
                    }
                },
                new BeanPropertyRowMapper<WorkAddress>(WorkAddress.class));


        List<HomeAddress> homeAddresses = jdbcTemplate.query("SELECT home_addresses.ID , home_addresses.ROAD , home_addresses.CITY , home_addresses.NUMBER FROM users_home_addresses inner join users on users_home_addresses.user_id  = users.id  " +
                        " inner join home_addresses on home_addresses.id =  users_home_addresses.home_address_id  WHERE user_id = ?",
                new PreparedStatementSetter() {
                    public void setValues(PreparedStatement ps) throws SQLException {
                        ps.setString(1, user_id);
                    }
                },
                new BeanPropertyRowMapper<>(HomeAddress.class)
        );


        userResponse.put("name", users.get(0).getName());
        userResponse.put("surname", users.get(0).getSurname());
        userResponse.put("birthdate", users.get(0).getBirthdate());
        userResponse.put("gender", users.get(0).getGender());
        userResponse.put("homeAddresses", homeAddresses);
        userResponse.put("workAddresses", workAddresses);


        return ResponseHandler.responseBuilder("User retrieved", HttpStatus.OK, userResponse, true);


    }


}

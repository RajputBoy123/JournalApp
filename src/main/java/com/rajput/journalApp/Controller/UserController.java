package com.rajput.journalApp.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rajput.journalApp.Repository.UserRepository;
import com.rajput.journalApp.Service.UserService;
import com.rajput.journalApp.Service.WeatherService;
import com.rajput.journalApp.api.response.WeatherResponse;
import com.rajput.journalApp.entity.User;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@Slf4j
@Tag(name = "User APIs")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.getAll();
    }


    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User userInDB = userService.findByUserName(userName);
        userInDB.setUsername(user.getUsername());
        userInDB.setPassword(user.getPassword());
        userService.saveNewUser(userInDB);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUserById() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUsername(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping
    public ResponseEntity<?> greeting() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse = weatherService.getWeather("Mumbai");

        try {
            ObjectMapper mapper = new ObjectMapper();
            log.info("Weather API response JSON: {}", mapper.writeValueAsString(weatherResponse));
        } catch (Exception e) {
            log.error("Failed to print weather response", e);
        }

        String greeting = "";
        if (weatherResponse != null && weatherResponse.getMain() != null) {
            greeting = ", Weather feels like " + weatherResponse.getMain().getFeelsLike()
                    + "°C, Condition: " + weatherResponse.getWeather().get(0).getDescription();
        }

        return new ResponseEntity<>("Hi " + authentication.getName() + greeting, HttpStatus.OK);
    }
}



package com.crio.coderhack.controller;

import com.crio.coderhack.dto.ScoreUpdateDto;
import com.crio.coderhack.dto.UserRequestDto;
import com.crio.coderhack.entity.User;
import com.crio.coderhack.service.UserService;
import java.util.List;
// import javax.validation.Valid;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/coderhack/api/v1/users")
@Slf4j
public class UserController {
  @Autowired
  private UserService userService;

  @PostMapping
  public ResponseEntity<User> createUser(@Valid @RequestBody UserRequestDto dto) {
    log.info("Creating user by ID: {}", dto.getUserId());
    return new ResponseEntity<>(userService.createUser(dto), HttpStatus.OK);

  }

  @GetMapping("/{userId}")
  public ResponseEntity<User> getUser(@PathVariable String userId) {
    log.info("Getting user by ID: {}", userId);
    return new ResponseEntity<>(userService.getUserById(userId), HttpStatus.OK);
  }

  @GetMapping
  public ResponseEntity<List<User>> getUsers() {
    log.info("Getting all users" );
    return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
  }

  @PutMapping("/{userId}")
  public ResponseEntity<User> updateScore(
      @PathVariable String userId,
      @Valid @RequestBody ScoreUpdateDto dto
  ) {
    log.info("Updating user by ID '{}' with score '{}'.", userId, dto.getScore());
    return new ResponseEntity<>(userService.updateScore(userId, dto.getScore()), HttpStatus.OK);
  }
  
  @DeleteMapping("/{userId}")
  public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
    log.info("Deleting user by ID: {}", userId);
    userService.deleteUser(userId);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
}

package com.crio.coderhack.service.implementations;

import com.crio.coderhack.dto.UserRequestDto;
import com.crio.coderhack.entity.User;
import com.crio.coderhack.enums.Badge;
import com.crio.coderhack.exception.ResourceAlreadyExistException;
import com.crio.coderhack.exception.ResourceNotFoundException;
import com.crio.coderhack.repository.UserRepository;
import com.crio.coderhack.service.UserService;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserServiceImpl implements UserService {
  @Autowired
  private UserRepository userRepository;

  @Override
  public User createUser(UserRequestDto dto) {
    if (userRepository.existsById(dto.getUserId())) {
      throw new ResourceAlreadyExistException(dto.getUserId(), "User");
    }
    User newUser = mapToUser(dto);
    log.info("Saving user to DB: {}", newUser);
    User savedUser = userRepository.save(newUser);
    log.info("Saved successfully!");
    return savedUser;
  }

  @Override
  public User getUserById(String userId) {
    return userRepository.findById(userId)
        .orElseThrow(() -> new ResourceNotFoundException(userId, "User"));
  }

  @Override
  public List<User> getAllUsers() {
    return userRepository.findAll(Sort.by("score").ascending());
  }

  @Override
  public User updateScore(String userId, int score) {
    if (score < 0 || score > 100) {
      throw new IllegalArgumentException("Score must be between 0 and 100");
    }
    User user = getUserById(userId);
      
    // Assume that the user won't loose the achieved badge/s if 
    // he/she gets lower score than previous one
    if (score > user.getScore()) {
        user.getBadges().addAll(Badge.evaluateBadges(score));
    }
    user.setScore(score);
    log.info("Updating user to DB: {}", user);
    User updatedUser =  userRepository.save(user);
    log.info("Updated sucessfully");
    return updatedUser;
  }

  @Override
  public void deleteUser(String userId) {
    if (!userRepository.existsById(userId)) {
      throw new ResourceNotFoundException(userId, "User");
    }
    userRepository.deleteById(userId);
  }

  private User mapToUser(UserRequestDto dto) {
    User user = new User();
    user.setUserId(dto.getUserId());
    user.setUsername(dto.getUsername());
    return user;
  }

}

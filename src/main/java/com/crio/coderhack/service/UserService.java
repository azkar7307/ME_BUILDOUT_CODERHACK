package com.crio.coderhack.service;

import com.crio.coderhack.dto.UserRequestDto;
import com.crio.coderhack.entity.User;
import java.util.List;

public interface UserService {
  
  User createUser(UserRequestDto dto);
  
  User getUserById(String userId);
  
  List<User> getAllUsers();
  
  User updateScore(String userId, int score);
  
  void deleteUser(String userId);
}


package com.crio.coderhack.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;
import com.crio.coderhack.dto.ScoreUpdateDto;
import com.crio.coderhack.dto.UserRequestDto;
import com.crio.coderhack.entity.User;
import com.crio.coderhack.enums.Badge;
import com.crio.coderhack.exception.ResourceAlreadyExistException;
import com.crio.coderhack.exception.ResourceNotFoundException;
import com.crio.coderhack.repository.UserRepository;
import com.crio.coderhack.service.implementations.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.STRICT_STUBS)
public class UserServiceImplTest {
	@Mock
  private UserRepository userRepository;

  @InjectMocks
  private UserServiceImpl userServiceImpl;

  private UserRequestDto requestDto;
  private ScoreUpdateDto updateDto;
	private User sampleUser;

  @BeforeEach
  void setup() {
    requestDto = new UserRequestDto();
		requestDto.setUserId("test123");
		requestDto.setUsername("test user");
    
		sampleUser = new User();
		sampleUser.setUserId(requestDto.getUserId());
		sampleUser.setUsername(requestDto.getUsername());
  }

  @Test
  void createUser_ShouldReturn_User() {
    // Setup
    when(userRepository.existsById(anyString())).thenReturn(false);
    when(userRepository.save(any(User.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));

    // Execute and varify
    User response = userServiceImpl.createUser(requestDto);

    assertNotNull(response.getUserId());
    assertEquals("test123", response.getUserId());
    verify(userRepository, times(1)).existsById(anyString());
    verify(userRepository, times(1)).save(any(User.class));
  }

  @Test
  void createDuplicateUser_ShouldThrow_ResourceAlreadyExistException() {
    
    // Setup
    when(userRepository.existsById(anyString())).thenReturn(true);

    // Execute & Verify
    assertThrows(
        ResourceAlreadyExistException.class, 
        () -> userServiceImpl.createUser(requestDto)
    );
    
    verify(userRepository, times(1)).existsById(anyString());
    verify(userRepository, never()).save(any(User.class));

  }

  @Test
  void GetUserById_Existing_ShouldReturn_User() {
    // Setup
    when(userRepository.findById(anyString()))
        .thenReturn(Optional.of(sampleUser));
    
    // Execute and varify
    User response = userServiceImpl.getUserById(requestDto.getUserId());
    assertEquals(sampleUser.getUserId(), response.getUserId());
    assertEquals(sampleUser.getUsername(), response.getUsername());

    verify(userRepository, times(1)).findById(anyString());
  }
  
  @Test
  void getUserById_NonExisting_ShouldThrow_ResourceNotFoundException() {
    when(userRepository.findById(anyString()))
        .thenReturn(Optional.empty());

    // Execute & Verify
    assertThrows(
        ResourceNotFoundException.class, 
        () -> userServiceImpl.getUserById(requestDto.getUserId())
    );

    verify(userRepository, times(1)).findById(anyString());
  }
  
  @Test
  void updateScore_shouldThrowException_whenScoreBelowZero() {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
        () -> userServiceImpl.updateScore("user1", -5));

    assertEquals("Score must be between 0 and 100", ex.getMessage());
    verify(userRepository, never()).findById(anyString());
    verify(userRepository, never()).save(any());
  }

  @Test
  void updateScore_shouldThrowException_whenScoreAbove100() {
    IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
        () -> userServiceImpl.updateScore("user1", 150));

    assertEquals("Score must be between 0 and 100", ex.getMessage());
    verify(userRepository, never()).findById(anyString());
    verify(userRepository, never()).save(any());
  }

  @Test
  void updateScore_shouldUpdate_whenScoreIsInValidRange() {

    when(userRepository.findById(anyString()))
        .thenReturn(Optional.of(sampleUser));
    when(userRepository.save(any(User.class)))
        .thenAnswer(invocation -> invocation.getArgument(0));

    User response = userServiceImpl.updateScore(sampleUser.getUserId(), 35);

    assertEquals(35, response.getScore());
    assertTrue(response.getBadges().contains(Badge.CODE_CHAMP));
    
    verify(userRepository, times(1)).findById(anyString());
    verify(userRepository, times(1)).save(any(User.class));
  }
}

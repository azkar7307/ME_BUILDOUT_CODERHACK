package com.crio.coderhack.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;
import com.crio.coderhack.service.UserService;
import com.crio.coderhack.controller.UserController;
import com.crio.coderhack.dto.ScoreUpdateDto;
import com.crio.coderhack.dto.UserRequestDto;
import com.crio.coderhack.entity.User;
import com.crio.coderhack.enums.Badge;
import com.crio.coderhack.exception.GlobalExceptionHandler;
import com.crio.coderhack.exception.ResourceAlreadyExistException;
import com.crio.coderhack.exception.ResourceNotFoundException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


@ExtendWith(MockitoExtension.class)
public class UserControllerTest {
	private MockMvc mockMvc;
  private ObjectMapper objectMapper = new ObjectMapper();

  @Mock
  private UserService userService;

  @InjectMocks
  private UserController userController;

  private UserRequestDto requestDto;
  private ScoreUpdateDto updateDto;
	private User sampleUser;

  @BeforeEach
  void setup() {
    mockMvc = standaloneSetup(userController)
    .setControllerAdvice(new GlobalExceptionHandler())
    .build();

		requestDto = new UserRequestDto();
		requestDto.setUserId("test123");
		requestDto.setUsername("test user");
    
		sampleUser = new User(requestDto.getUserId(),
				requestDto.getUsername(),
				45,
				EnumSet.of(Badge.CODE_NINJA, Badge.CODE_MASTER));
  }

  // GET ALL MEMES USERS
  @Test
  void getUsers_ShouldReturn_allUsers() throws Exception {
    // Setup
    User sampleUser2 = new User();
		sampleUser2.setUserId("test124");
		sampleUser2.setUsername("test user 2");

    List<User> sortedUsers = Arrays.asList(sampleUser2, sampleUser);
    when(userService.getAllUsers()).thenReturn(sortedUsers);

    // Execute & Verify
    mockMvc.perform(get("/coderhack/api/v1/users"))
        .andExpect(status().isOk())
        .andExpect(status().is(200))
        .andExpect(jsonPath("$.length()").value(2))
        .andExpect(jsonPath("$[0].userId").value("test124"))
        .andExpect(jsonPath("$[1].userId").value("test123"));
		
		verify(userService).getAllUsers();
  }

  @Test
  void getAllUsers_ShouldReturn_EmptyList() throws Exception {
    // Setup
    when(userService.getAllUsers()).thenReturn(List.of());

    // Execute & Verify
    mockMvc.perform(get("/coderhack/api/v1/users"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(0));
		
		verify(userService).getAllUsers();
  }

  // GET MEME BY ID TESTS
  @Test
  void getUserId_Existing_ShouldReturn_User() throws Exception {
    // Setup

    when(userService.getUserById(anyString())).thenReturn(sampleUser);

    // Execute & Verify
    mockMvc.perform(get("/coderhack/api/v1/users/test123"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.userId").value("test123"))
        .andExpect(jsonPath("$.username").value("test user"));
  
		verify(userService).getUserById(anyString());
	}

  @Test
  void getMemeById_NonExisting_ShouldReturn_404() throws Exception {
    // Setup
    when(userService.getUserById(anyString()))
        .thenThrow(new ResourceNotFoundException("user999", "User"));


		// Execute & Verify
    mockMvc.perform(get("/coderhack/api/v1/users/user999"))
        .andExpect(status().isNotFound())
        .andExpect(status().is(404))
        .andExpect(jsonPath("$.message").value("User with ID 'user999' not found."))
        .andExpect(jsonPath("$.status").value(404))
        .andExpect(jsonPath("$.error").value("Not Found"))
        .andExpect(jsonPath("$.path").value("/coderhack/api/v1/users/user999"));
  
		verify(userService).getUserById(anyString());
	}

  // CREATE USER TESTS
  @Test
  void createUser_ShouldReturn_User() throws Exception {
    // Setup
    when(userService.createUser(any(UserRequestDto.class))).thenReturn(sampleUser);

    // Execute & Verify
    mockMvc.perform(post("/coderhack/api/v1/users")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(requestDto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.userId").value("test123"))
        .andExpect(jsonPath("$.username").value("test user"));

    verify(userService).createUser(any(UserRequestDto.class));
  }

  
  @Test
  void createUser_Duplicate_ShouldReturn_409() throws Exception {
    // Setup
    when(userService.createUser(any(UserRequestDto.class)))
        .thenThrow(new ResourceAlreadyExistException(requestDto.getUserId(), "User"));

    // Execute & Verify
    mockMvc.perform(post("/coderhack/api/v1/users")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(requestDto)))
        .andExpect(status().isConflict())
        .andExpect(status().is(409))
        .andExpect(jsonPath("$.message").value("User with ID '"
                + requestDto.getUserId() 
                + "' already exist."))
        .andExpect(jsonPath("$.status").value(409))
        .andExpect(jsonPath("$.error").value("Conflict"))
        .andExpect(jsonPath("$.path").value("/coderhack/api/v1/users"));
  }
    
}

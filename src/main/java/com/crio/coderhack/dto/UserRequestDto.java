package com.crio.coderhack.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserRequestDto {
  
  @NotBlank (message = "userId cannot be null/empty")
  private String userId;

  @NotBlank (message = "username cannot be null/empty")
  private String username;
}


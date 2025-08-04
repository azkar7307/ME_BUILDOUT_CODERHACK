package com.crio.coderhack.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ScoreUpdateDto {

  @Min(value = 0, message = "score must be between 0 and 100 inclusively")
  @Max(value = 100, message = "score must be between 0 and 100 inclusively")
  private int score;
}

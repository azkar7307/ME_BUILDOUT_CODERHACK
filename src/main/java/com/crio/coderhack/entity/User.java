package com.crio.coderhack.entity;

import com.crio.coderhack.enums.Badge;
import java.util.EnumSet;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
  @Id
  private String userId;

  private String username;

  @Indexed 
  private int score = 0;

  private Set<Badge> badges = EnumSet.noneOf(Badge.class);

}

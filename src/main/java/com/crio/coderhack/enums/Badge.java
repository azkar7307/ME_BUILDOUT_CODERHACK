package com.crio.coderhack.enums;

import java.util.EnumSet;
import java.util.Set;

public enum Badge {
  CODE_NINJA,
  CODE_CHAMP,
  CODE_MASTER;

  // Static method to get badges based on the score
  public static Set<Badge> evaluateBadges(int score) {
    Set<Badge> result = EnumSet.noneOf(Badge.class);

    if (score >= 1) result.add(CODE_NINJA);
    if (score >= 30) result.add(CODE_CHAMP);
    if (score >= 60) result.add(CODE_MASTER);

    return result;
  }
}

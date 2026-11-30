// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot.util;

import com.ctre.phoenix6.StatusCode;
import java.util.function.Supplier;

public class PhoenixUtil {
  /**
   * Runs the command up to {@code maxAttempts} times and returns the last status.
   *
   * @throws IllegalArgumentException if {@code maxAttempts} is less than one
   */
  public static StatusCode tryUntilOk(int maxAttempts, Supplier<StatusCode> command) {
    if (maxAttempts < 1) {
      throw new IllegalArgumentException("maxAttempts must be at least 1");
    }

    StatusCode status = command.get();
    for (int attempt = 1; attempt < maxAttempts && !status.isOK(); attempt++) {
      status = command.get();
    }
    return status;
  }
}

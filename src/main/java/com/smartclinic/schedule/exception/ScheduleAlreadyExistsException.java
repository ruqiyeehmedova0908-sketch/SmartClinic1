package com.smartclinic.schedule.exception;

import java.time.DayOfWeek;

public class ScheduleAlreadyExistsException extends RuntimeException {
  public ScheduleAlreadyExistsException(DayOfWeek dayOfWeek) {
    super("Doctor already has a schedule for " + dayOfWeek);
  }
}
package com.example.collab.domain;

import java.time.LocalDateTime;

public class NotificationConfirmation {
  private Integer confirmationId;
  private Integer notificationId;
  private Integer userId;
  private LocalDateTime confirmTime;
  public Integer getConfirmationId() { return confirmationId; }
  public void setConfirmationId(Integer confirmationId) { this.confirmationId = confirmationId; }
  public Integer getNotificationId() { return notificationId; }
  public void setNotificationId(Integer notificationId) { this.notificationId = notificationId; }
  public Integer getUserId() { return userId; }
  public void setUserId(Integer userId) { this.userId = userId; }
  public LocalDateTime getConfirmTime() { return confirmTime; }
  public void setConfirmTime(LocalDateTime confirmTime) { this.confirmTime = confirmTime; }
}

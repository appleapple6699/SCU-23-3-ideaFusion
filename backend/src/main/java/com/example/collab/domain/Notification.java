package com.example.collab.domain;

import java.time.LocalDateTime;

public class Notification {
  private Integer notificationId;
  private Integer publisherId;
  private Integer groupId;
  private LocalDateTime publishTime;
  private String title;
  private String content;
  private Integer isPinned;
  public Integer getNotificationId() { return notificationId; }
  public void setNotificationId(Integer notificationId) { this.notificationId = notificationId; }
  public Integer getPublisherId() { return publisherId; }
  public void setPublisherId(Integer publisherId) { this.publisherId = publisherId; }
  public Integer getGroupId() { return groupId; }
  public void setGroupId(Integer groupId) { this.groupId = groupId; }
  public LocalDateTime getPublishTime() { return publishTime; }
  public void setPublishTime(LocalDateTime publishTime) { this.publishTime = publishTime; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public Integer getIsPinned() { return isPinned; }
  public void setIsPinned(Integer isPinned) { this.isPinned = isPinned; }
}

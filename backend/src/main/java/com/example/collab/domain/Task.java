package com.example.collab.domain;

import java.time.LocalDateTime;

public class Task {
  private Integer taskId;
  private Integer groupId;
  private Integer publisherId;
  private String title;
  private String content;
  private LocalDateTime publishTime;
  private LocalDateTime deadline;
  private Integer isValid;
  public Integer getTaskId() { return taskId; }
  public void setTaskId(Integer taskId) { this.taskId = taskId; }
  public Integer getGroupId() { return groupId; }
  public void setGroupId(Integer groupId) { this.groupId = groupId; }
  public Integer getPublisherId() { return publisherId; }
  public void setPublisherId(Integer publisherId) { this.publisherId = publisherId; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public LocalDateTime getPublishTime() { return publishTime; }
  public void setPublishTime(LocalDateTime publishTime) { this.publishTime = publishTime; }
  public LocalDateTime getDeadline() { return deadline; }
  public void setDeadline(LocalDateTime deadline) { this.deadline = deadline; }
  public Integer getIsValid() { return isValid; }
  public void setIsValid(Integer isValid) { this.isValid = isValid; }
}

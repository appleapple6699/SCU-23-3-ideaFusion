package com.example.collab.domain;

import java.time.LocalDateTime;

public class Group {
  private Integer groupId;
  private String groupName;
  private String description;
  private Integer status;
  private LocalDateTime createdTime;
  private Integer createdByUserId;
  public Integer getGroupId() { return groupId; }
  public void setGroupId(Integer groupId) { this.groupId = groupId; }
  public String getGroupName() { return groupName; }
  public void setGroupName(String groupName) { this.groupName = groupName; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public Integer getStatus() { return status; }
  public void setStatus(Integer status) { this.status = status; }
  public LocalDateTime getCreatedTime() { return createdTime; }
  public void setCreatedTime(LocalDateTime createdTime) { this.createdTime = createdTime; }
  public Integer getCreatedByUserId() { return createdByUserId; }
  public void setCreatedByUserId(Integer createdByUserId) { this.createdByUserId = createdByUserId; }
}

package com.example.collab.domain;

import java.time.LocalDateTime;

public class User {
  private Integer userId;
  private String password;
  private String nickname;
  private Integer groupId;
  private Integer groupPermission;
  private Integer isAdmin;
  private Integer isActive;
  private LocalDateTime unfreezeDateTime;
  private LocalDateTime createdAt;
  public Integer getUserId() { return userId; }
  public void setUserId(Integer userId) { this.userId = userId; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
  public String getNickname() { return nickname; }
  public void setNickname(String nickname) { this.nickname = nickname; }
  public Integer getGroupId() { return groupId; }
  public void setGroupId(Integer groupId) { this.groupId = groupId; }
  public Integer getGroupPermission() { return groupPermission; }
  public void setGroupPermission(Integer groupPermission) { this.groupPermission = groupPermission; }
  public Integer getIsAdmin() { return isAdmin; }
  public void setIsAdmin(Integer isAdmin) { this.isAdmin = isAdmin; }
  public Integer getIsActive() { return isActive; }
  public void setIsActive(Integer isActive) { this.isActive = isActive; }
  public LocalDateTime getUnfreezeDateTime() { return unfreezeDateTime; }
  public void setUnfreezeDateTime(LocalDateTime unfreezeDateTime) { this.unfreezeDateTime = unfreezeDateTime; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

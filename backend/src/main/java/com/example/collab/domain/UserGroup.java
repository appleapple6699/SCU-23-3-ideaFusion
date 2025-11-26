package com.example.collab.domain;

import java.time.LocalDateTime;

public class UserGroup {
  private Integer userGroupId;
  private Integer userId;
  private Integer groupId;
  private Integer groupPermission;
  private LocalDateTime joinTime;
  private Integer status;
  public Integer getUserGroupId() { return userGroupId; }
  public void setUserGroupId(Integer userGroupId) { this.userGroupId = userGroupId; }
  public Integer getUserId() { return userId; }
  public void setUserId(Integer userId) { this.userId = userId; }
  public Integer getGroupId() { return groupId; }
  public void setGroupId(Integer groupId) { this.groupId = groupId; }
  public Integer getGroupPermission() { return groupPermission; }
  public void setGroupPermission(Integer groupPermission) { this.groupPermission = groupPermission; }
  public LocalDateTime getJoinTime() { return joinTime; }
  public void setJoinTime(LocalDateTime joinTime) { this.joinTime = joinTime; }
  public Integer getStatus() { return status; }
  public void setStatus(Integer status) { this.status = status; }
}

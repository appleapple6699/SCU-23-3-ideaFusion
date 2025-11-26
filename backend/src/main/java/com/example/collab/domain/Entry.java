package com.example.collab.domain;

import java.time.LocalDateTime;

public class Entry {
  private Integer entryId;
  private Integer taskId;
  private Integer submitterId;
  private String summary;
  private String content;
  private LocalDateTime submitTime;
  private Integer auditStatus;
  public Integer getEntryId() { return entryId; }
  public void setEntryId(Integer entryId) { this.entryId = entryId; }
  public Integer getTaskId() { return taskId; }
  public void setTaskId(Integer taskId) { this.taskId = taskId; }
  public Integer getSubmitterId() { return submitterId; }
  public void setSubmitterId(Integer submitterId) { this.submitterId = submitterId; }
  public String getSummary() { return summary; }
  public void setSummary(String summary) { this.summary = summary; }
  public String getContent() { return content; }
  public void setContent(String content) { this.content = content; }
  public LocalDateTime getSubmitTime() { return submitTime; }
  public void setSubmitTime(LocalDateTime submitTime) { this.submitTime = submitTime; }
  public Integer getAuditStatus() { return auditStatus; }
  public void setAuditStatus(Integer auditStatus) { this.auditStatus = auditStatus; }
}

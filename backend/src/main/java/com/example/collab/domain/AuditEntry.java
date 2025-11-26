package com.example.collab.domain;

import java.time.LocalDateTime;

public class AuditEntry {
  private Integer auditEntryId;
  private Integer entryId;
  private Integer auditorId;
  private LocalDateTime auditTime;
  private Integer auditResult;
  private String description;
  public Integer getAuditEntryId() { return auditEntryId; }
  public void setAuditEntryId(Integer auditEntryId) { this.auditEntryId = auditEntryId; }
  public Integer getEntryId() { return entryId; }
  public void setEntryId(Integer entryId) { this.entryId = entryId; }
  public Integer getAuditorId() { return auditorId; }
  public void setAuditorId(Integer auditorId) { this.auditorId = auditorId; }
  public LocalDateTime getAuditTime() { return auditTime; }
  public void setAuditTime(LocalDateTime auditTime) { this.auditTime = auditTime; }
  public Integer getAuditResult() { return auditResult; }
  public void setAuditResult(Integer auditResult) { this.auditResult = auditResult; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
}

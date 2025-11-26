package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.domain.AuditEntry;
import com.example.collab.mapper.AuditEntryMapper;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auditentries")
public class AuditEntryController {
  private final AuditEntryMapper mapper;
  public AuditEntryController(AuditEntryMapper mapper) { this.mapper = mapper; }
  @PostMapping
  public ApiResponse<Integer> create(@RequestBody AuditEntry ae) { mapper.insert(ae); mapper.updateEntryStatus(ae.getEntryId()); return ApiResponse.ok(ae.getAuditEntryId()); }
}

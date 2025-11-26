package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.domain.Entry;
import com.example.collab.mapper.EntryMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/entries")
public class EntryController {
  private final EntryMapper mapper;
  public EntryController(EntryMapper mapper) { this.mapper = mapper; }
  @PostMapping
  public ApiResponse<Integer> create(@RequestBody Entry e) { return ApiResponse.ok(mapper.insert(e)); }
  @GetMapping
  public ApiResponse<List<Entry>> list(@RequestParam(required=false) Integer taskId, @RequestParam(required=false) Integer needAudit) {
    if (needAudit != null && needAudit == 1) return ApiResponse.ok(mapper.listNeedAudit());
    return ApiResponse.ok(taskId==null? mapper.listNeedAudit(): mapper.listByTask(taskId));
  }
}

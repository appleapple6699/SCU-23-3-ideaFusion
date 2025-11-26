package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.domain.Notification;
import com.example.collab.mapper.NotificationMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
  private final NotificationMapper mapper;
  public NotificationController(NotificationMapper mapper) { this.mapper = mapper; }
  @PostMapping
  public ApiResponse<Integer> create(@RequestBody Notification n) { return ApiResponse.ok(mapper.insert(n)); }
  @GetMapping
  public ApiResponse<List<Notification>> list(@RequestParam(required=false) Integer groupId) { return ApiResponse.ok(groupId==null? mapper.listAll(): mapper.listByGroup(groupId)); }
}

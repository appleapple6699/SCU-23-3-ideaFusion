package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.mapper.NotificationConfirmationMapper;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notificationconfirmations")
public class NotificationConfirmationController {
  private final NotificationConfirmationMapper mapper;
  public NotificationConfirmationController(NotificationConfirmationMapper mapper) { this.mapper = mapper; }
  @PostMapping
  public ApiResponse<Integer> confirm(@RequestParam Integer notificationId, @RequestParam Integer userId) { return ApiResponse.ok(mapper.insert(notificationId, userId)); }
}

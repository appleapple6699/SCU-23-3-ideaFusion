package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.domain.Notification;
import com.example.collab.mapper.NotificationMapper;
import com.example.collab.mapper.UserMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
  private final NotificationMapper mapper;
  private final UserMapper userMapper;
  public NotificationController(NotificationMapper mapper, UserMapper userMapper) { this.mapper = mapper; this.userMapper = userMapper; }
  @PostMapping
  public ApiResponse<Integer> create(@RequestParam(required=false) Integer adminId, @RequestBody Notification n) {
    if (n.getPublisherId() == null && adminId != null) {
      com.example.collab.domain.User admin = userMapper.findById(adminId);
      if (admin == null || admin.getIsAdmin() == null || admin.getIsAdmin() != 1) return ApiResponse.fail(4001, "需要管理员权限");
      n.setPublisherId(adminId);
    }
    if (n.getTitle() == null || n.getTitle().isEmpty()) return ApiResponse.fail(4003, "标题不能为空");
    if (n.getContent() == null || n.getContent().isEmpty()) return ApiResponse.fail(4003, "内容不能为空");
    if (n.getIsPinned() == null) n.setIsPinned(0);
    return ApiResponse.ok(mapper.insert(n));
  }
  @GetMapping
  public ApiResponse<List<Notification>> list(@RequestParam(required=false) Integer groupId) { return ApiResponse.ok(groupId==null? mapper.listAll(): mapper.listByGroup(groupId)); }
}

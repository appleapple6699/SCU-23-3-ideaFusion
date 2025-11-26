package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.domain.Group;
import com.example.collab.mapper.GroupMapper;
import com.example.collab.mapper.UserMapper;
import com.example.collab.mapper.UserGroupMapper;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/groups")
public class GroupController {
  private final GroupMapper groupMapper;
  private final UserGroupMapper userGroupMapper;
  private final UserMapper userMapper;
  public GroupController(GroupMapper groupMapper, UserGroupMapper userGroupMapper, UserMapper userMapper) { this.groupMapper = groupMapper; this.userGroupMapper = userGroupMapper; this.userMapper = userMapper; }
  @PostMapping
  public ApiResponse<Integer> create(@RequestBody Group g) {
    g.setStatus(0);
    groupMapper.insert(g);
    return ApiResponse.ok(g.getGroupId());
  }
  @GetMapping
  public ApiResponse<List<Group>> list(@RequestParam Integer status) { return ApiResponse.ok(groupMapper.listByStatus(status)); }
  @PatchMapping("/{id}/status")
  public ApiResponse<Integer> updateStatus(@PathVariable Integer id, @RequestParam Integer adminId, @RequestBody(required=false) Group g, @RequestParam(required=false) Integer status) {
    com.example.collab.domain.User admin = userMapper.findById(adminId);
    if (admin == null || admin.getIsAdmin() == null || admin.getIsAdmin() != 1) return ApiResponse.fail(4001, "需要管理员权限");
    Integer s = (g != null && g.getStatus() != null) ? g.getStatus() : status;
    if (s == null) return ApiResponse.fail(4002, "缺少状态");
    return ApiResponse.ok(groupMapper.updateStatus(id, s));
  }
  @DeleteMapping("/{id}/disband")
  public ApiResponse<Integer> disband(@PathVariable Integer id, @RequestParam Integer adminId) {
    com.example.collab.domain.User admin = userMapper.findById(adminId);
    if (admin == null || admin.getIsAdmin() == null || admin.getIsAdmin() != 1) return ApiResponse.fail(4001, "需要管理员权限");
    return ApiResponse.ok(groupMapper.disband(id));
  }
  @PostMapping("/{id}/transfer")
  @Transactional
  public ApiResponse<Integer> transfer(@PathVariable Integer id, @RequestBody TransferReq req) {
    userGroupMapper.updatePermission(req.oldLeaderId, id, 0);
    userGroupMapper.updatePermission(req.newLeaderId, id, 2);
    return ApiResponse.ok(1);
  }
  public static class TransferReq {
    public Integer oldLeaderId;
    public Integer newLeaderId;
  }
}

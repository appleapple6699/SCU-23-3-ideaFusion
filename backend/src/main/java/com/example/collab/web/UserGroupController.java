package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.domain.UserGroup;
import com.example.collab.mapper.UserGroupMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usergroups")
public class UserGroupController {
  private final UserGroupMapper mapper;
  public UserGroupController(UserGroupMapper mapper) { this.mapper = mapper; }
  @PostMapping("/apply")
  public ApiResponse<Integer> apply(@RequestBody UserGroup ug) { ug.setStatus(0); return ApiResponse.ok(mapper.insert(ug)); }
  @GetMapping("/applications")
  public ApiResponse<List<UserGroup>> applications(@RequestParam Integer groupId) { return ApiResponse.ok(mapper.listApplicationsByGroup(groupId)); }
  @PatchMapping("/update")
  public ApiResponse<Integer> update(@RequestBody UserGroup ug) { return ApiResponse.ok(mapper.updateStatus(ug.getUserId(), ug.getGroupId(), ug.getStatus())); }
  @DeleteMapping("/{groupId}/member/{userId}")
  public ApiResponse<Integer> remove(@PathVariable Integer groupId, @PathVariable Integer userId) { return ApiResponse.ok(mapper.deleteMember(userId, groupId)); }
}

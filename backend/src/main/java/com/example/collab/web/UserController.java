package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.domain.User;
import com.example.collab.mapper.UserMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
  private final UserMapper userMapper;
  public UserController(UserMapper userMapper) { this.userMapper = userMapper; }
  @PostMapping("/register")
  public ApiResponse<Integer> register(@RequestBody User u) {
    try {
      User exists = userMapper.findByNickname(u.getNickname());
      if (exists != null) return ApiResponse.fail(2001, "昵称已存在");
      userMapper.insert(u);
      return ApiResponse.ok(u.getUserId());
    } catch (Exception e) {
      return ApiResponse.fail(500, e.getMessage());
    }
  }
  @PostMapping("/register2")
  public ApiResponse<Integer> register2(@RequestBody User u) {
    return ApiResponse.ok(1);
  }
  @PostMapping("/login")
  public ApiResponse<User> login(@RequestBody User u) {
    User exists = userMapper.findByNickname(u.getNickname());
    if (exists == null) return ApiResponse.fail(2002, "用户不存在");
    if (exists.getIsActive() != null && exists.getIsActive() == 0) return ApiResponse.fail(2004, "账号已冻结");
    if (!exists.getPassword().equals(u.getPassword())) return ApiResponse.fail(2003, "密码错误");
    return ApiResponse.ok(exists);
  }
  @GetMapping
  public ApiResponse<List<User>> list() { return ApiResponse.ok(userMapper.listAll()); }
  @GetMapping("/me")
  public ApiResponse<User> me(@RequestParam Integer id) {
    return ApiResponse.ok(userMapper.findById(id));
  }
  @GetMapping("/isadmin")
  public ApiResponse<Integer> isadmin(@RequestParam Integer id) {
    User u = userMapper.findById(id);
    int flag = (u != null && u.getIsAdmin() != null && u.getIsAdmin() == 1) ? 1 : 0;
    return ApiResponse.ok(flag);
  }
  @PatchMapping("/me")
  public ApiResponse<Integer> update(@RequestBody User u) { return ApiResponse.ok(userMapper.update(u)); }
  @PatchMapping("/{id}/freeze")
  public ApiResponse<Integer> freeze(@PathVariable Integer id, @RequestParam Integer adminId) {
    User admin = userMapper.findById(adminId);
    if (admin == null || admin.getIsAdmin() == null || admin.getIsAdmin() != 1) return ApiResponse.fail(4001, "需要管理员权限");
    return ApiResponse.ok(userMapper.freeze(id));
  }
  @PatchMapping("/{id}/unfreeze")
  public ApiResponse<Integer> unfreeze(@PathVariable Integer id, @RequestParam Integer adminId) {
    User admin = userMapper.findById(adminId);
    if (admin == null || admin.getIsAdmin() == null || admin.getIsAdmin() != 1) return ApiResponse.fail(4001, "需要管理员权限");
    return ApiResponse.ok(userMapper.unfreeze(id));
  }
}

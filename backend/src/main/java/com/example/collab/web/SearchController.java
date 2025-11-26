package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.domain.Group;
import com.example.collab.domain.Task;
import com.example.collab.domain.User;
import com.example.collab.mapper.GroupMapper;
import com.example.collab.mapper.TaskMapper;
import com.example.collab.mapper.UserMapper;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/search")
public class SearchController {
  private final UserMapper userMapper; private final GroupMapper groupMapper; private final TaskMapper taskMapper;
  public SearchController(UserMapper u, GroupMapper g, TaskMapper t) { this.userMapper = u; this.groupMapper = g; this.taskMapper = t; }
  @GetMapping
  public ApiResponse<List<Map<String,Object>>> search(@RequestParam("q") String q) {
    List<Map<String,Object>> res = new ArrayList<>();
    for (User u : userMapper.listAll()) if (u.getNickname()!=null && u.getNickname().contains(q)) res.add(item("成员", u.getNickname(), "用户ID="+u.getUserId()));
    for (Group g : groupMapper.listByStatus(1)) if (g.getGroupName()!=null && g.getGroupName().contains(q)) res.add(item("组", g.getGroupName(), "组ID="+g.getGroupId()));
    for (Task t : taskMapper.listAll()) if (t.getTitle()!=null && t.getTitle().contains(q)) res.add(item("任务", t.getTitle(), "任务ID="+t.getTaskId()));
    return ApiResponse.ok(res);
  }
  private Map<String,Object> item(String type, String name, String desc) {
    Map<String,Object> m = new HashMap<>(); m.put("type", type); m.put("name", name); m.put("desc", desc); return m;
  }
}

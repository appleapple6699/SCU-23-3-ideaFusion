package com.example.collab.web;

import com.example.collab.common.ApiResponse;
import com.example.collab.domain.Task;
import com.example.collab.mapper.TaskMapper;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
  private final TaskMapper mapper;
  public TaskController(TaskMapper mapper) { this.mapper = mapper; }
  @PostMapping
  public ApiResponse<Integer> create(@RequestBody Task t) { return ApiResponse.ok(mapper.insert(t)); }
  @PutMapping("/{id}")
  public ApiResponse<Integer> update(@PathVariable Integer id, @RequestBody Task t) { t.setTaskId(id); return ApiResponse.ok(mapper.update(t)); }
  @DeleteMapping("/{id}")
  public ApiResponse<Integer> delete(@PathVariable Integer id) { return ApiResponse.ok(mapper.delete(id)); }
  @GetMapping
  public ApiResponse<List<Task>> list(@RequestParam(required=false) Integer groupId) { return ApiResponse.ok(groupId==null? mapper.listAll(): mapper.listByGroup(groupId)); }
}

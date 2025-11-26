package com.example.collab.mapper;

import com.example.collab.domain.Task;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface TaskMapper {
  int insert(Task t);
  int update(Task t);
  int delete(@Param("id") Integer id);
  List<Task> listByGroup(@Param("groupId") Integer groupId);
  List<Task> listAll();
}

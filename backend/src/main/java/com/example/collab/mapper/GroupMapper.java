package com.example.collab.mapper;

import com.example.collab.domain.Group;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface GroupMapper {
  int insert(Group g);
  List<Group> listByStatus(@Param("status") Integer status);
  int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
  int disband(@Param("id") Integer id);
}

package com.example.collab.mapper;

import com.example.collab.domain.UserGroup;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UserGroupMapper {
  int insert(UserGroup ug);
  List<UserGroup> listApplicationsByGroup(@Param("groupId") Integer groupId);
  int updateStatus(@Param("userId") Integer userId, @Param("groupId") Integer groupId, @Param("status") Integer status);
  int updatePermission(@Param("userId") Integer userId, @Param("groupId") Integer groupId, @Param("permission") Integer permission);
  int deleteMember(@Param("userId") Integer userId, @Param("groupId") Integer groupId);
}

package com.example.collab.mapper;

import com.example.collab.domain.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UserMapper {
  int insert(User u);
  User findByNickname(@Param("nickname") String nickname);
  User findById(@Param("id") Integer id);
  List<User> listAll();
  int update(User u);
  int freeze(@Param("id") Integer id);
  int unfreeze(@Param("id") Integer id);
}

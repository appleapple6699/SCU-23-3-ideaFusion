package com.example.collab.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface NotificationConfirmationMapper {
  int insert(@Param("notificationId") Integer notificationId, @Param("userId") Integer userId);
}

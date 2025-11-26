package com.example.collab.mapper;

import com.example.collab.domain.Notification;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface NotificationMapper {
  int insert(Notification n);
  List<Notification> listByGroup(@Param("groupId") Integer groupId);
  List<Notification> listAll();
}

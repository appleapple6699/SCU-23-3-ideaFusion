package com.example.collab.mapper;

import com.example.collab.domain.Entry;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface EntryMapper {
  int insert(Entry e);
  List<Entry> listByTask(@Param("taskId") Integer taskId);
  List<Entry> listNeedAudit();
}

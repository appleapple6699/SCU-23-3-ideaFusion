package com.example.collab.mapper;

import com.example.collab.domain.AuditEntry;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AuditEntryMapper {
  int insert(AuditEntry ae);
  int updateEntryStatus(@Param("entryId") Integer entryId);
}

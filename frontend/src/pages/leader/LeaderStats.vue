<template>
  <el-card header="数据统计">
    <el-row :gutter="16">
      <el-col :span="8"><el-statistic title="任务完成率" :value="stats.taskCompleteRate + '%'"/></el-col>
      <el-col :span="8"><el-statistic title="审核通过率" :value="stats.auditPassRate + '%'"/></el-col>
      <el-col :span="8"><el-statistic title="通知确认率" :value="stats.noticeConfirmRate + '%'"/></el-col>
    </el-row>
  </el-card>
</template>
<script setup>
import { ref } from 'vue'
const stats = ref({ taskCompleteRate: 0, auditPassRate: 0, noticeConfirmRate: 0 })
</script>

<template>
  <el-row :gutter="16">
    <el-col :span="8">
      <el-card header="个人信息">
        <el-descriptions :column="1" size="small" border>
          <el-descriptions-item label="用户ID">{{ userInfo.user_id ?? '-' }}</el-descriptions-item>
          <el-descriptions-item label="昵称">{{ userInfo.nickname ?? '-' }}</el-descriptions-item>
          <el-descriptions-item label="身份">{{ userInfo.is_admin===1 ? '管理员' : '普通用户' }}</el-descriptions-item>
          <el-descriptions-item label="状态">{{ userInfo.is_active===1 ? '正常' : '已冻结' }}</el-descriptions-item>
          <el-descriptions-item label="创建时间">{{ formatTime(userInfo.created_at) }}</el-descriptions-item>
        </el-descriptions>
      </el-card>
    </el-col>
    <el-col :span="8">
      <el-card header="所属组">
        <el-descriptions :column="1" size="small" border>
          <el-descriptions-item label="组ID">{{ userInfo.group_id ?? '暂无' }}</el-descriptions-item>
        </el-descriptions>
      </el-card>
    </el-col>
    <el-col :span="8">
      <el-card header="通知概览">{{ notifications.length }} 条</el-card>
    </el-col>
  </el-row>
 </template>
<script setup>
import { ref, onMounted } from 'vue'
import dayjs from 'dayjs'
import api from '../api'
const userInfo = ref({}); const notifications = ref([])
const formatTime = (t) => t ? dayjs(t).format('YYYY-MM-DD HH:mm:ss') : '-'
onMounted(async () => {
  try {
    const local = JSON.parse(localStorage.getItem('user') || 'null')
    const id = local?.user_id
    if (id) {
      const u = await api.get('/users/me', { params: { id } });
      const data = u.data?.data || {}
      if (data && data.is_admin == null && local?.is_admin != null) data.is_admin = local.is_admin
      userInfo.value = data
    }
  } catch {}
  const n = await api.get('/notifications'); notifications.value = n.data?.data || []
})
</script>

<template>
  <el-card header="任务浏览">
    <el-table :data="list" stripe>
      <el-table-column prop="taskId" label="ID" width="80"/>
      <el-table-column prop="title" label="标题"/>
      <el-table-column prop="deadline" label="截止时间" width="180"/>
    </el-table>
  </el-card>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../../api'
const list = ref([])
onMounted(async () => { const { data } = await api.get('/tasks'); list.value = data?.data || [] })
</script>

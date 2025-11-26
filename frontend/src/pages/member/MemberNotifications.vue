<template>
  <el-card header="通知">
    <el-table :data="list" stripe>
      <el-table-column prop="notificationId" label="ID" width="80"/>
      <el-table-column prop="title" label="标题"/>
      <el-table-column prop="publishTime" label="发布时间" width="180"/>
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="confirm(row.notificationId)">确认</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../../api'
const list = ref([])
const load = async () => { const { data } = await api.get('/notifications', { params: { groupId: 1 } }); list.value = data?.data || [] }
const confirm = async (id) => { await api.post('/notificationconfirmations', null, { params: { notificationId: id, userId: 1 } }) }
onMounted(load)
</script>

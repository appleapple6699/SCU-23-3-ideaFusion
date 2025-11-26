<template>
  <el-card header="成员管理">
    <el-table :data="applications" stripe>
      <el-table-column prop="userId" label="用户ID" width="100"/>
      <el-table-column prop="nickname" label="昵称"/>
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-button size="small" type="success" @click="approve(row)">通过</el-button>
          <el-button size="small" type="danger" @click="reject(row)">拒绝</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../../api'
const applications = ref([])
const load = async () => { const { data } = await api.get('/usergroups/applications', { params: { groupId: 1 } }); applications.value = data?.data || [] }
const approve = async (row) => { await api.patch('/usergroups/update', { userId: row.userId, groupId: 1, status: 1 }); load() }
const reject = async (row) => { await api.patch('/usergroups/update', { userId: row.userId, groupId: 1, status: 2 }); load() }
onMounted(load)
</script>

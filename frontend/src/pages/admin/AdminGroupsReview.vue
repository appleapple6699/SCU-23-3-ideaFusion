<template>
  <el-card header="组审核">
    <el-table :data="list" stripe>
      <el-table-column prop="groupId" label="组ID" width="100"/>
      <el-table-column prop="groupName" label="组名"/>
      <el-table-column prop="createdByUserId" label="创建者" width="120"/>
      <el-table-column label="操作" width="200">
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
const list = ref([])
const load = async () => { const { data } = await api.get('/groups', { params: { status: 0 } }); list.value = data?.data || [] }
const user = JSON.parse(localStorage.getItem('user')||'null')
const approve = async (row) => { await api.patch(`/groups/${row.groupId}/status`, { status: 1 }, { params: { adminId: user?.user_id } }); load() }
const reject = async (row) => { await api.patch(`/groups/${row.groupId}/status`, { status: 2 }, { params: { adminId: user?.user_id } }); load() }
onMounted(load)
</script>

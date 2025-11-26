<template>
  <el-card header="违规处理">
    <el-table :data="list" stripe>
      <el-table-column prop="id" label="违规ID" width="100"/>
      <el-table-column prop="groupId" label="组ID" width="120"/>
      <el-table-column prop="reason" label="原因"/>
      <el-table-column label="操作" width="200">
        <template #default="{ row }">
          <el-button size="small" type="danger" @click="disband(row.groupId)">解散组</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../../api'
const list = ref([])
const load = async () => { const { data } = await api.get('/entries', { params: { needAudit: 1 } }); list.value = data?.data || [] }
const user = JSON.parse(localStorage.getItem('user')||'null')
const disband = async (groupId) => { await api.delete(`/groups/${groupId}/disband`, { params: { adminId: user?.user_id } }); load() }
onMounted(load)
</script>

<template>
  <el-card header="用户管理">
    <el-table :data="list" stripe>
      <el-table-column prop="user_id" label="用户ID" width="100"/>
      <el-table-column prop="nickname" label="昵称"/>
      <el-table-column prop="is_active" label="状态" width="100"/>
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-button size="small" @click="freeze(row.user_id)">冻结</el-button>
          <el-button size="small" type="success" @click="unfreeze(row.user_id)">解冻</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../../api'
const list = ref([])
const load = async () => { const { data } = await api.get('/users'); list.value = data?.data || [] }
const user = JSON.parse(localStorage.getItem('user')||'null')
const freeze = async (id) => { await api.patch(`/users/${id}/freeze`, null, { params: { adminId: user?.user_id } }); load() }
const unfreeze = async (id) => { await api.patch(`/users/${id}/unfreeze`, null, { params: { adminId: user?.user_id } }); load() }
onMounted(load)
</script>

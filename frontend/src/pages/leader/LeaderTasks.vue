<template>
  <el-card header="任务管理">
    <el-form :inline="true" @submit.prevent>
      <el-form-item><el-input v-model="form.title" placeholder="任务标题"/></el-form-item>
      <el-form-item><el-date-picker v-model="form.deadline" type="datetime" placeholder="截止时间"/></el-form-item>
      <el-form-item><el-button type="primary" @click="create">发布任务</el-button></el-form-item>
    </el-form>
    <el-table :data="list" stripe style="margin-top:12px">
      <el-table-column prop="taskId" label="ID" width="80"/>
      <el-table-column prop="title" label="标题"/>
      <el-table-column prop="deadline" label="截止时间" width="180"/>
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-button size="small" @click="update(row)">修改</el-button>
          <el-button size="small" type="danger" @click="remove(row.taskId)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../../api'
const form = ref({ title: '', deadline: '' })
const list = ref([])
const load = async () => { const { data } = await api.get('/tasks'); list.value = data?.data || [] }
const create = async () => { await api.post('/tasks', { ...form.value, groupId: 1, publisherId: 1, isValid: 1 }); form.value={ title:'', deadline:'' }; load() }
const update = async (row) => { await api.put(`/tasks/${row.taskId}`, row); load() }
const remove = async (id) => { await api.delete(`/tasks/${id}`); load() }
onMounted(load)
</script>

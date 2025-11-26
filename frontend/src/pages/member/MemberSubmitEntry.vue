<template>
  <el-card header="条目提交">
    <el-form :model="form" label-width="90px" @submit.prevent>
      <el-form-item label="任务ID"><el-input v-model="form.taskId" /></el-form-item>
      <el-form-item label="概述"><el-input v-model="form.summary" /></el-form-item>
      <el-form-item label="内容"><el-input v-model="form.content" type="textarea" /></el-form-item>
      <el-form-item><el-button type="primary" @click="submit">提交</el-button></el-form-item>
    </el-form>
  </el-card>
</template>
<script setup>
import { ref } from 'vue'
import api from '../../api'
const form = ref({ taskId: '', summary: '', content: '' })
const submit = async () => { await api.post('/entries', { ...form.value, submitterId: 1, auditStatus: 0 }) }
</script>

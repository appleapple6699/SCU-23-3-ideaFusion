<template>
  <el-card header="权限转让">
    <el-form :inline="true" @submit.prevent>
      <el-form-item label="新组长ID"><el-input v-model="newLeaderId" /></el-form-item>
      <el-form-item><el-button type="primary" @click="transfer">转让</el-button></el-form-item>
    </el-form>
  </el-card>
</template>
<script setup>
import { ref } from 'vue'
import api from '../../api'
const newLeaderId = ref('')
const transfer = async () => { await api.post('/groups/1/transfer', { newLeaderId: Number(newLeaderId.value) }) }
</script>

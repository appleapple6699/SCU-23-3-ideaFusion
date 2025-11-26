<template>
  <el-card header="组内通知">
    <el-form :model="form" label-width="90px" @submit.prevent>
      <el-form-item label="标题"><el-input v-model="form.title"/></el-form-item>
      <el-form-item label="内容"><el-input v-model="form.content" type="textarea"/></el-form-item>
      <el-form-item><el-button type="primary" @click="publish">发布</el-button></el-form-item>
    </el-form>
  </el-card>
</template>
<script setup>
import { ref } from 'vue'
import api from '../../api'
const form = ref({ title: '', content: '' })
const publish = async () => { await api.post('/notifications', { ...form.value, groupId: 1, publisherId: 1 }) }
</script>

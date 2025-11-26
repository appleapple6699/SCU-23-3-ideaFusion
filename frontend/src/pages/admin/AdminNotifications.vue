<template>
  <el-card header="系统通知">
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
import { ElMessage } from 'element-plus'
const form = ref({ title: '', content: '' })
const user = JSON.parse(localStorage.getItem('user')||'null')
const publish = async () => {
  try {
    const res = await api.post('/notifications', { ...form.value, groupId: null, publisherId: user?.user_id, isPinned: 0 })
    if (res.data?.error_code === 0) {
      ElMessage.success('发布成功')
      form.value = { title: '', content: '' }
    } else {
      ElMessage.error(res.data?.msg || '发布失败')
    }
  } catch (e) {
    ElMessage.error(e?.message || '网络错误')
  }
}
</script>

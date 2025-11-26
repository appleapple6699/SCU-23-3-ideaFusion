<template>
  <el-card header="注册">
    <el-form :model="form" label-width="80px" @submit.prevent>
      <el-form-item label="用户名"><el-input v-model="form.nickname" /></el-form-item>
      <el-form-item label="密码"><el-input v-model="form.password" type="password" /></el-form-item>
      <el-form-item><el-button type="primary" @click="submit">注册</el-button></el-form-item>
    </el-form>
  </el-card>
</template>
<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import api from '../api'
const form = ref({ nickname: '', password: '' })
const loading = ref(false)
const submit = async () => {
  if (loading.value) return
  loading.value = true
  try {
    const res = await api.post('/users/register', form.value)
    if (res.data.error_code === 0) {
      ElMessage.success('注册成功')
      window.location.href = '/login'
    } else {
      ElMessage.error(res.data.msg || '注册失败')
    }
  } catch (e) {
    ElMessage.error(e?.msg || '网络错误')
  } finally {
    loading.value = false
  }
}
</script>

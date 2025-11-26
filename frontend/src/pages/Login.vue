<template>
  <el-card header="登录">
    <el-form :model="form" label-width="80px" @submit.prevent>
      <el-form-item label="用户名"><el-input v-model="form.nickname" /></el-form-item>
      <el-form-item label="密码"><el-input v-model="form.password" type="password" /></el-form-item>
      <el-form-item><el-button type="primary" @click="submit">登录</el-button></el-form-item>
    </el-form>
  </el-card>
</template>
<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import api from '../api'
const form = ref({ nickname: '', password: '' })
const submit = async () => {
  try {
    const res = await api.post('/users/login', form.value)
    if (res.data.error_code === 0) {
      const u = res.data.data
      if (u?.is_active === 0) { ElMessage.error('账号已冻结'); return }
      if (u && u.is_admin == null) u.is_admin = u.isAdmin ?? 0
      localStorage.setItem('user', JSON.stringify(u))
      ElMessage.success(u?.is_admin===1 ? '管理员登录成功' : '登录成功')
      window.location.href = '/dashboard'
    } else {
      ElMessage.error(res.data.msg || '登录失败')
    }
  } catch (e) {
    ElMessage.error(e?.msg || '网络错误')
  }
}
</script>

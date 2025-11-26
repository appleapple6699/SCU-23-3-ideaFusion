<template>
  <el-card header="申请创建组">
    <el-form :model="form" label-width="90px" style="max-width:520px">
      <el-form-item label="组名"><el-input v-model="form.groupName" placeholder="请输入组名"/></el-form-item>
      <el-form-item label="描述"><el-input v-model="form.description" type="textarea" :rows="4" placeholder="请输入描述"/></el-form-item>
      <el-form-item>
        <el-button type="primary" @click="submit">提交申请</el-button>
      </el-form-item>
      <div style="color:#888">提交后进入“管理员-组审核”，由管理员通过后生效</div>
    </el-form>
  </el-card>
</template>
<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import api from '../../api'
const form = ref({ groupName: '', description: '' })
const user = JSON.parse(localStorage.getItem('user')||'null')
const submit = async () => {
  if (!form.value.groupName) { ElMessage.error('请填写组名'); return }
  try {
    const payload = { ...form.value, createdByUserId: user?.user_id }
    const res = await api.post('/groups', payload)
    if (res.data?.error_code === 0) {
      ElMessage.success('已提交，待管理员审核')
      form.value = { groupName: '', description: '' }
    } else {
      ElMessage.error(res.data?.msg || '提交失败')
    }
  } catch (e) {
    ElMessage.error(e?.message || '网络错误')
  }
}
</script>

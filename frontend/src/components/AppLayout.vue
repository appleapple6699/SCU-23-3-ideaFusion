<template>
  <el-container style="height:100vh">
    <el-aside width="240px">
      <div style="padding:16px;font-weight:bold">协作系统</div>
      <el-menu router>
        <el-menu-item index="/dashboard">总览</el-menu-item>
        <el-menu-item index="/search">搜索</el-menu-item>
        <el-sub-menu index="admin" v-if="user && user.is_admin===1">
          <template #title>管理员</template>
          <el-menu-item index="/admin/groups/review">组审核</el-menu-item>
          <el-menu-item index="/admin/violations">违规处理</el-menu-item>
          <el-menu-item index="/admin/notifications">系统通知</el-menu-item>
          <el-menu-item index="/admin/users">用户管理</el-menu-item>
        </el-sub-menu>
        <el-sub-menu index="leader">
          <template #title>组长</template>
          <el-menu-item index="/leader/tasks">任务管理</el-menu-item>
          <el-menu-item index="/leader/members">成员管理</el-menu-item>
          <el-menu-item index="/leader/notifications">组内通知</el-menu-item>
          <el-menu-item index="/leader/stats">数据统计</el-menu-item>
          <el-menu-item index="/leader/transfer">权限转让</el-menu-item>
          <el-menu-item index="/leader/groups/apply">申请创建组</el-menu-item>
        </el-sub-menu>
        <el-sub-menu index="member">
          <template #title>组员</template>
          <el-menu-item index="/member/tasks">任务浏览</el-menu-item>
          <el-menu-item index="/member/entries/submit">条目提交</el-menu-item>
          <el-menu-item index="/member/entries/audit">条目审核</el-menu-item>
          <el-menu-item index="/member/notifications">通知</el-menu-item>
        </el-sub-menu>
        
      </el-menu>
    </el-aside>
    <el-container>
      <el-header style="display:flex;justify-content:flex-end;align-items:center;gap:8px">
        <template v-if="!user">
          <el-button type="primary" @click="$router.push('/login')">登录</el-button>
          <el-button @click="$router.push('/register')">注册</el-button>
        </template>
        <template v-else>
          <span>当前用户：{{ user.nickname }}<span v-if="user.is_admin===1">（管理员）</span></span>
          <el-button @click="openEdit">修改信息</el-button>
          <el-button @click="logout">退出</el-button>
        </template>
      </el-header>
      <el-dialog v-model="editVisible" title="修改个人信息" width="420px">
        <el-form :model="form" label-width="90px">
          <el-form-item label="昵称"><el-input v-model="form.nickname" /></el-form-item>
          <el-form-item label="密码"><el-input v-model="form.password" type="password" /></el-form-item>
        </el-form>
        <template #footer>
          <el-button @click="editVisible=false">取消</el-button>
          <el-button type="primary" @click="save">保存</el-button>
        </template>
      </el-dialog>
      <el-main>
        <slot />
      </el-main>
    </el-container>
  </el-container>
 </template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../api'
import { ElMessage } from 'element-plus'
const user = ref(null)
const editVisible = ref(false)
const form = ref({ nickname: '', password: '' })
const loadUser = () => {
  try {
    const u = JSON.parse(localStorage.getItem('user') || 'null');
    if (u) { if (u.is_admin == null) u.is_admin = u.isAdmin ?? 0 }
    if (u && (u.is_admin == null || u.is_admin === undefined) && u.user_id) {
      api.get('/users/isadmin', { params: { id: u.user_id } }).then(res => {
        const flag = res.data?.data === 1 ? 1 : 0
        u.is_admin = flag
        localStorage.setItem('user', JSON.stringify(u))
        user.value = u
      })
    } else {
      user.value = u
    }
  } catch {}
}
const logout = () => { localStorage.removeItem('user'); user.value = null }
const openEdit = () => {
  form.value.nickname = user.value?.nickname || ''
  form.value.password = ''
  editVisible.value = true
}
const save = async () => {
  if (!user.value?.user_id) return
  const payload = { userId: user.value.user_id, nickname: form.value.nickname, password: form.value.password || user.value.password }
  const res = await api.patch('/users/me', payload)
  if (res.data?.error_code === 0) {
    const updated = { ...user.value, nickname: payload.nickname, password: payload.password }
    localStorage.setItem('user', JSON.stringify(updated))
    user.value = updated
    ElMessage.success('保存成功')
    editVisible.value = false
  } else {
    ElMessage.error(res.data?.msg || '保存失败')
  }
}
onMounted(loadUser)
</script>

<template>
  <el-card header="搜索">
    <el-form :inline="true" @submit.prevent>
      <el-form-item><el-input v-model="keyword" placeholder="组/任务/成员" /></el-form-item>
      <el-form-item><el-button type="primary" @click="search">搜索</el-button></el-form-item>
    </el-form>
    <el-table :data="list" stripe style="margin-top:12px">
      <el-table-column prop="type" label="类型" width="120"/>
      <el-table-column prop="name" label="名称"/>
      <el-table-column prop="desc" label="描述"/>
    </el-table>
  </el-card>
</template>
<script setup>
import { ref } from 'vue'
import api from '../api'
const keyword = ref(''); const list = ref([])
const search = async () => { const { data } = await api.get('/search', { params: { q: keyword.value } }); list.value = data?.data || [] }
</script>

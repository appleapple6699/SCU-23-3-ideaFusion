<template>
  <el-card header="条目审核">
    <el-table :data="list" stripe>
      <el-table-column prop="entryId" label="条目ID" width="100"/>
      <el-table-column prop="summary" label="概述"/>
      <el-table-column label="操作" width="220">
        <template #default="{ row }">
          <el-button size="small" type="success" @click="audit(row.entryId,1)">通过</el-button>
          <el-button size="small" type="danger" @click="audit(row.entryId,0)">不通过</el-button>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import api from '../../api'
const list = ref([])
const load = async () => { const { data } = await api.get('/entries', { params: { needAudit: 1 } }); list.value = data?.data || [] }
const audit = async (entryId, result) => { await api.post('/auditentries', { entryId, auditorId: 1, auditResult: result }); load() }
onMounted(load)
</script>

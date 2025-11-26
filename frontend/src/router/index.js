import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/', redirect: '/dashboard' },
  { path: '/login', component: () => import('../pages/Login.vue') },
  { path: '/register', component: () => import('../pages/Register.vue') },
  { path: '/dashboard', component: () => import('../pages/Dashboard.vue') },
  { path: '/search', component: () => import('../pages/Search.vue') },
  { path: '/admin/groups/review', component: () => import('../pages/admin/AdminGroupsReview.vue') },
  { path: '/admin/violations', component: () => import('../pages/admin/AdminViolations.vue') },
  { path: '/admin/notifications', component: () => import('../pages/admin/AdminNotifications.vue') },
  { path: '/admin/users', component: () => import('../pages/admin/AdminUsers.vue') },
  { path: '/leader/tasks', component: () => import('../pages/leader/LeaderTasks.vue') },
  { path: '/leader/members', component: () => import('../pages/leader/LeaderMembers.vue') },
  { path: '/leader/notifications', component: () => import('../pages/leader/LeaderNotifications.vue') },
  { path: '/leader/stats', component: () => import('../pages/leader/LeaderStats.vue') },
  { path: '/leader/transfer', component: () => import('../pages/leader/LeaderTransfer.vue') },
  { path: '/leader/groups/apply', component: () => import('../pages/leader/LeaderCreateGroup.vue') },
  { path: '/member/tasks', component: () => import('../pages/member/MemberTasks.vue') },
  { path: '/member/entries/submit', component: () => import('../pages/member/MemberSubmitEntry.vue') },
  { path: '/member/entries/audit', component: () => import('../pages/member/MemberAuditEntries.vue') },
  { path: '/member/notifications', component: () => import('../pages/member/MemberNotifications.vue') },
  
]

export default createRouter({ history: createWebHistory(), routes })

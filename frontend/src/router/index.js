import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

/**
 * 路由配置
 */
const routes = [
  // 登录页
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue')
  },
  // 注册页
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue')
  },
  // 首页（博客列表）
  {
    path: '/',
    name: 'Home',
    component: () => import('@/views/Home.vue')
  },
  // 博客详情页
  {
    path: '/blog/:id',
    name: 'BlogDetail',
    component: () => import('@/views/BlogDetail.vue')
  },
  // 我的博客（需要登录）
  {
    path: '/my-blogs',
    name: 'MyBlogs',
    component: () => import('@/views/MyBlogs.vue'),
    meta: { requiresAuth: true }
  },
  // 创建博客（需要登录）
  {
    path: '/create-blog',
    name: 'CreateBlog',
    component: () => import('@/views/CreateEditBlog.vue'),
    meta: { requiresAuth: true }
  },
  // 编辑博客（需要登录）
  {
    path: '/edit-blog/:id',
    name: 'EditBlog',
    component: () => import('@/views/CreateEditBlog.vue'),
    meta: { requiresAuth: true }
  }
]

/**
 * 创建路由实例
 */
const router = createRouter({
  history: createWebHistory(),
  routes
})

/**
 * 路由守卫
 * 在每次路由跳转前检查是否需要登录
 */
router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  // 如果路由需要登录且用户未登录，则跳转到登录页
  if (to.meta.requiresAuth && !userStore.isLoggedIn) {
    next('/login')
  } else {
    next()
  }
})

export default router

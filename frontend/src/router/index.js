import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/Register.vue')
  },
  {
    path: '/',
    name: 'Home',
    component: () => import('@/views/Home.vue')
  },
  {
    path: '/blog/:id',
    name: 'BlogDetail',
    component: () => import('@/views/BlogDetail.vue')
  },
  {
    path: '/my-blogs',
    name: 'MyBlogs',
    component: () => import('@/views/MyBlogs.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/create-blog',
    name: 'CreateBlog',
    component: () => import('@/views/CreateEditBlog.vue'),
    meta: { requiresAuth: true }
  },
  {
    path: '/edit-blog/:id',
    name: 'EditBlog',
    component: () => import('@/views/CreateEditBlog.vue'),
    meta: { requiresAuth: true }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  if (to.meta.requiresAuth && !userStore.isLoggedIn) {
    next('/login')
  } else {
    next()
  }
})

export default router

import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

/**
 * 用户状态管理
 * 使用Pinia存储用户信息和token
 */
export const useUserStore = defineStore('user', () => {
  // 用户token，从localStorage读取
  const token = ref(localStorage.getItem('token') || '')
  const userId = ref(localStorage.getItem('userId') || '')
  const username = ref(localStorage.getItem('username') || '')
  const nickname = ref(localStorage.getItem('nickname') || '')

  // 计算属性：是否已登录
  const isLoggedIn = computed(() => !!token.value)

  /**
   * 设置用户信息
   * 同时更新store和localStorage
   */
  function setUser(data) {
    token.value = data.token
    userId.value = data.userId
    username.value = data.username
    nickname.value = data.nickname
    localStorage.setItem('token', data.token)
    localStorage.setItem('userId', data.userId)
    localStorage.setItem('username', data.username)
    localStorage.setItem('nickname', data.nickname)
  }

  /**
   * 退出登录
   * 清空用户信息和localStorage
   */
  function logout() {
    token.value = ''
    userId.value = ''
    username.value = ''
    nickname.value = ''
    localStorage.removeItem('token')
    localStorage.removeItem('userId')
    localStorage.removeItem('username')
    localStorage.removeItem('nickname')
  }

  return {
    token,
    userId,
    username,
    nickname,
    isLoggedIn,
    setUser,
    logout
  }
})

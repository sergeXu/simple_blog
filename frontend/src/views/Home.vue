<template>
  <div class="home">
    <el-container>
      <el-header class="header">
        <div class="header-content">
          <h1 class="logo">SimpleBlog</h1>
          <div class="header-right">
            <el-input
              v-model="searchKeyword"
              placeholder="搜索博客"
              style="width: 300px; margin-right: 20px;"
              clearable
              @keyup.enter="handleSearch"
            >
              <template #append>
                <el-button @click="handleSearch">
                  <el-icon><Search /></el-icon>
                </el-button>
              </template>
            </el-input>
            <template v-if="userStore.isLoggedIn">
              <span class="username">{{ userStore.nickname }}</span>
              <el-button @click="goToMyBlogs">我的博客</el-button>
              <el-button @click="goToCreate">写博客</el-button>
              <el-button type="danger" @click="handleLogout">退出</el-button>
            </template>
            <template v-else>
              <router-link to="/login">
                <el-button type="primary">登录</el-button>
              </router-link>
              <router-link to="/register">
                <el-button>注册</el-button>
              </router-link>
            </template>
          </div>
        </div>
      </el-header>
      <el-main class="main">
        <div class="blog-list">
          <el-card v-for="blog in blogs" :key="blog.id" class="blog-card" @click="goToDetail(blog.id)">
            <h3 class="blog-title">{{ blog.title }}</h3>
            <p class="blog-content">{{ blog.content }}</p>
            <div class="blog-meta">
              <span>发布于: {{ formatDate(blog.createdAt) }}</span>
            </div>
          </el-card>
        </div>
        <div class="pagination" v-if="total > 0">
          <el-pagination
            v-model:current-page="currentPage"
            v-model:page-size="pageSize"
            :total="total"
            :page-sizes="[10, 20, 50]"
            layout="total, sizes, prev, pager, next, jumper"
            @size-change="fetchBlogs"
            @current-change="fetchBlogs"
          />
        </div>
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Search } from '@element-plus/icons-vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { blogApi } from '@/api'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()
const blogs = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const searchKeyword = ref('')

const fetchBlogs = async () => {
  try {
    let res
    if (searchKeyword.value) {
      res = await blogApi.searchBlogs({
        keyword: searchKeyword.value,
        page: currentPage.value - 1,
        size: pageSize.value
      })
    } else {
      res = await blogApi.getBlogs({
        page: currentPage.value - 1,
        size: pageSize.value
      })
    }
    blogs.value = res.data.content
    total.value = res.data.totalElements
  } catch (error) {
    ElMessage.error('获取博客列表失败')
  }
}

const handleSearch = () => {
  currentPage.value = 1
  fetchBlogs()
}

const goToDetail = (id) => {
  router.push(`/blog/${id}`)
}

const goToMyBlogs = () => {
  router.push('/my-blogs')
}

const goToCreate = () => {
  router.push('/create-blog')
}

const handleLogout = async () => {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    userStore.logout()
    router.push('/')
    ElMessage.success('已退出登录')
  } catch {
  }
}

const formatDate = (dateStr) => {
  const date = new Date(dateStr)
  return date.toLocaleString()
}

onMounted(() => {
  fetchBlogs()
})
</script>

<style scoped>
.home {
  min-height: 100vh;
}
.header {
  background: #fff;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  padding: 0;
}
.header-content {
  max-width: 1200px;
  margin: 0 auto;
  height: 100%;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.logo {
  font-size: 24px;
  color: #409eff;
  margin: 0;
}
.header-right {
  display: flex;
  align-items: center;
}
.username {
  margin-right: 10px;
}
.main {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px 0;
}
.blog-card {
  margin-bottom: 20px;
  cursor: pointer;
  transition: box-shadow 0.3s;
}
.blog-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}
.blog-title {
  margin-bottom: 10px;
  font-size: 18px;
}
.blog-content {
  color: #606266;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
}
.blog-meta {
  margin-top: 10px;
  color: #909399;
  font-size: 14px;
}
.pagination {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}
</style>

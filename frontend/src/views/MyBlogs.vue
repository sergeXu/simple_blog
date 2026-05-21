<template>
  <div class="my-blogs">
    <el-container>
      <el-header class="header">
        <div class="header-content">
          <h1 class="logo">我的博客</h1>
          <div class="header-right">
            <el-button @click="goHome">首页</el-button>
            <el-button type="primary" @click="goToCreate">写博客</el-button>
            <el-button type="danger" @click="handleLogout">退出</el-button>
          </div>
        </div>
      </el-header>
      <el-main class="main">
        <div class="blog-list">
          <el-card v-for="blog in blogs" :key="blog.id" class="blog-card">
            <div class="blog-header">
              <h3 class="blog-title" @click="goToDetail(blog.id)">{{ blog.title }}</h3>
              <div class="blog-actions">
                <el-button size="small" @click="goToEdit(blog.id)">编辑</el-button>
                <el-button size="small" type="danger" @click="handleDelete(blog.id)">删除</el-button>
              </div>
            </div>
            <p class="blog-content">{{ blog.content }}</p>
            <div class="blog-meta">
              <span>发布于: {{ formatDate(blog.createdAt) }}</span>
              <span v-if="blog.updatedAt">更新于: {{ formatDate(blog.updatedAt) }}</span>
            </div>
          </el-card>
        </div>
        <el-empty v-if="blogs.length === 0 && !loading" description="还没有博客，快去写一篇吧！" />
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
import { ElMessage, ElMessageBox } from 'element-plus'
import { blogApi } from '@/api'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()
const blogs = ref([])
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)
const loading = ref(false)

const fetchBlogs = async () => {
  loading.value = true
  try {
    const res = await blogApi.getMyBlogs({
      page: currentPage.value - 1,
      size: pageSize.value
    })
    blogs.value = res.data.content
    total.value = res.data.totalElements
  } catch (error) {
    ElMessage.error('获取博客列表失败')
  } finally {
    loading.value = false
  }
}

const goToDetail = (id) => {
  router.push(`/blog/${id}`)
}

const goToEdit = (id) => {
  router.push(`/edit-blog/${id}`)
}

const goToCreate = () => {
  router.push('/create-blog')
}

const goHome = () => {
  router.push('/')
}

const handleDelete = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除这篇博客吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await blogApi.deleteBlog(id)
    ElMessage.success('删除成功')
    fetchBlogs()
  } catch (error) {
    if (error !== 'cancel') {
      ElMessage.error('删除失败')
    }
  }
}

const handleLogout = async () => {
  try {
    await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    userStore.logout()
    router.push('/login')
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
.main {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px 0;
}
.blog-card {
  margin-bottom: 20px;
}
.blog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}
.blog-title {
  font-size: 18px;
  cursor: pointer;
  margin: 0;
}
.blog-title:hover {
  color: #409eff;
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
  display: flex;
  gap: 20px;
}
.pagination {
  display: flex;
  justify-content: center;
  margin-top: 20px;
}
</style>

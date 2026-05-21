<template>
  <div class="blog-detail">
    <el-container>
      <el-header class="header">
        <div class="header-content">
          <el-button @click="router.back()">返回</el-button>
        </div>
      </el-header>
      <el-main class="main">
        <el-card v-if="blog" class="detail-card">
          <h1 class="blog-title">{{ blog.title }}</h1>
          <div class="blog-meta">
            <span>发布于: {{ formatDate(blog.createdAt) }}</span>
            <span v-if="blog.updatedAt">更新于: {{ formatDate(blog.updatedAt) }}</span>
          </div>
          <div class="blog-content">
            <p>{{ blog.content }}</p>
          </div>
        </el-card>
        <el-empty v-else description="博客不存在" />
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { blogApi } from '@/api'

const route = useRoute()
const router = useRouter()
const blog = ref(null)

const fetchBlog = async () => {
  try {
    const res = await blogApi.getBlog(route.params.id)
    blog.value = res.data
  } catch (error) {
    ElMessage.error('获取博客失败')
  }
}

const formatDate = (dateStr) => {
  const date = new Date(dateStr)
  return date.toLocaleString()
}

onMounted(() => {
  fetchBlog()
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
  align-items: center;
}
.main {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px 0;
}
.detail-card {
  padding: 30px;
}
.blog-title {
  margin-bottom: 20px;
  font-size: 28px;
}
.blog-meta {
  margin-bottom: 30px;
  color: #909399;
  font-size: 14px;
  display: flex;
  gap: 20px;
}
.blog-content {
  line-height: 1.8;
  font-size: 16px;
  white-space: pre-wrap;
}
</style>

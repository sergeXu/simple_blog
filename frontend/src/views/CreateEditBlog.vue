<template>
  <div class="create-edit-blog">
    <el-container>
      <el-header class="header">
        <div class="header-content">
          <h1 class="logo">{{ isEdit ? '编辑博客' : '写博客' }}</h1>
          <div class="header-right">
            <el-button @click="goBack">取消</el-button>
            <el-button type="primary" @click="handleSubmit" :loading="loading">保存</el-button>
          </div>
        </div>
      </el-header>
      <el-main class="main">
        <el-card>
          <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
            <el-form-item label="标题" prop="title">
              <el-input v-model="form.title" placeholder="请输入博客标题" />
            </el-form-item>
            <el-form-item label="内容" prop="content">
              <el-input
                v-model="form.content"
                type="textarea"
                :rows="15"
                placeholder="请输入博客内容"
              />
            </el-form-item>
          </el-form>
        </el-card>
      </el-main>
    </el-container>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { blogApi } from '@/api'

const route = useRoute()
const router = useRouter()
const formRef = ref(null)
const loading = ref(false)
const blogId = ref(null)
const form = ref({
  title: '',
  content: ''
})
const rules = {
  title: [{ required: true, message: '请输入标题', trigger: 'blur' }],
  content: [{ required: true, message: '请输入内容', trigger: 'blur' }]
}

const isEdit = computed(() => !!route.params.id)

const fetchBlog = async () => {
  try {
    const res = await blogApi.getBlog(route.params.id)
    form.value.title = res.data.title
    form.value.content = res.data.content
    blogId.value = res.data.id
  } catch (error) {
    ElMessage.error('获取博客失败')
  }
}

const handleSubmit = async () => {
  await formRef.value.validate()
  loading.value = true
  try {
    if (isEdit.value) {
      await blogApi.updateBlog(blogId.value, form.value)
      ElMessage.success('更新成功')
    } else {
      await blogApi.createBlog(form.value)
      ElMessage.success('发布成功')
    }
    router.push('/my-blogs')
  } catch (error) {
  } finally {
    loading.value = false
  }
}

const goBack = () => {
  router.back()
}

onMounted(() => {
  if (isEdit.value) {
    fetchBlog()
  }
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
</style>

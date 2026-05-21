import request from './request'

export const authApi = {
  login(data) {
    return request({
      url: '/auth/login',
      method: 'post',
      data
    })
  },
  register(data) {
    return request({
      url: '/auth/register',
      method: 'post',
      data
    })
  }
}

export const blogApi = {
  getBlogs(params) {
    return request({
      url: '/blogs',
      method: 'get',
      params
    })
  },
  getBlog(id) {
    return request({
      url: `/blogs/${id}`,
      method: 'get'
    })
  },
  getMyBlogs(params) {
    return request({
      url: '/blogs/user',
      method: 'get',
      params
    })
  },
  createBlog(data) {
    return request({
      url: '/blogs',
      method: 'post',
      data
    })
  },
  updateBlog(id, data) {
    return request({
      url: `/blogs/${id}`,
      method: 'put',
      data
    })
  },
  deleteBlog(id) {
    return request({
      url: `/blogs/${id}`,
      method: 'delete'
    })
  },
  searchBlogs(params) {
    return request({
      url: '/blogs/search',
      method: 'get',
      params
    })
  }
}

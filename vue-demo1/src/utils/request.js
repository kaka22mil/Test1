import axios from 'axios'
import { ElMessage } from 'element-plus'
import store from '@/store'

const api = axios.create({
    baseURL: 'http://localhost:8080/api',
    headers: {
        'Content-Type': 'application/json'
    }
})

// 请求拦截器
api.interceptors.request.use(config => {
    // 优先从 Vuex 获取 token，如果不存在再从 localStorage 获取
    const token = store.state.auth.token || localStorage.getItem('hr_token')
    if (token) {
        config.headers.Authorization = `Bearer ${token}`
    }
    return config
}, error => {
    return Promise.reject(error)
})

// 响应拦截器
api.interceptors.response.use(response => {
    return response.data
}, error => {
    if (error.response?.status === 403) {
        ElMessage.error('权限不足或登录已过期')
        // 清空无效token
        store.commit('auth/LOGOUT')
        localStorage.removeItem('hr_token')
    }
    return Promise.reject(error)
})

export default api
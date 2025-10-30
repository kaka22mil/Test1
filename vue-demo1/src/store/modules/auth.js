// store/modules/auth.js
import { login, logout } from '@/api/auth'
import { setAuthHeader, removeAuthHeader } from '@/utils/auth'

const state = {
    token: null,
    user: null,
    username: null, // 新增username字段
    isAuthenticated: false
}

const mutations = {
    SET_TOKEN(state, { token, username }) { // 修改SET_TOKEN接收username
        state.token = token
        state.username = username // 存储用户名
        state.isAuthenticated = true
        localStorage.setItem('token', token)
        localStorage.setItem('username', username) // 存储用户名
    },
    LOGOUT(state) {
        state.token = null
        state.user = null
        state.username = null // 清空用户名
        state.isAuthenticated = false
        localStorage.removeItem('token')
        localStorage.removeItem('username') // 移除用户名
    }
}

const actions = {
    async login({ commit }, credentials) {
        try {
            const response = await login(credentials)
            console.log('完整响应:', response) // 调试用

            // 兼容多种响应结构
            const token = response.data?.token ||
                response.data?.access_token ||
                response.data?.data?.token

            if (!token) {
                throw new Error(`Token未找到，实际响应: ${JSON.stringify(response.data)}`)
            }

            commit('SET_TOKEN', {
                token: 'mock-token',
                username: credentials.username
            })
            return { token: 'mock-token' }
        } catch (error) {
            console.error('登录失败详情:', error)
            throw error
        }
    },

    async logout({ commit }) {
        try {
            await logout()
            commit('LOGOUT')
            removeAuthHeader()
        } catch (error) {
            console.error('登出失败:', error)
            throw error
        }
    },

    initializeAuth({ commit }) {
        const token = localStorage.getItem('token')
        const username = localStorage.getItem('username') // 初始化时读取用户名
        if (token && username) {
            commit('SET_TOKEN', { token, username })
        }
    }
}

const getters = {
    isAuthenticated: state => state.isAuthenticated,
    currentUsername: state => state.username, // 新增getter获取当前用户名
    isAdmin: state => state.username === 'admin', // 判断是否是admin
    isHr: state => ['hr1', 'tech1', 'market1', 'finance1'].includes(state.username) // 判断是否是hr1
}

export default {
    namespaced: true,
    state,
    mutations,
    actions,
    getters
}
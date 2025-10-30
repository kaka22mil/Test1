import { createRouter, createWebHistory } from 'vue-router'
import Home from '@/views/Home.vue'
import Login from '@/views/auth/Login.vue'
import Register from '@/views/auth/Register.vue'
import DepartmentList from '@/views/department/DepartmentList.vue'
import EmployeeList from '@/views/employee/EmployeeList.vue'
import store from '@/store'

const routes = [
    {
        path: '/login',
        name: 'Login',
        component: Login,
        meta: { title: '登录', guestOnly: true }
    },
    {
        path: '/register',
        name: 'Register',
        component: Register,
        meta: { title: '注册', guestOnly: true }
    },
    {
        path: '/',
        component: Home, // 使用布局组件作为父组件
        meta: { requiresAuth: true },
        children: [
            {
                path: '',
                name: 'Home',
                meta: { title: '首页' }
            },
            {
                path: 'departments',
                name: 'DepartmentList',
                component: DepartmentList,
                meta: { title: '部门管理' }
            },
            {
                path: 'employees',
                name: 'EmployeeList',
                component: EmployeeList,
                meta: { title: '员工管理' }
            }
        ]
    },
    {
        path: '/:pathMatch(.*)*',
        name: 'NotFound',
        component: () => import('@/views/NotFound.vue'),
        meta: { title: '404' }
    },
    // 在routes数组中添加
    {
        path: '/profile',
        name: 'Profile',
        component: () => import('@/views/Profile.vue'),
        meta: {
            title: '个人中心',
            requiresAuth: true
        }
    }
]

const router = createRouter({
    history: createWebHistory('/'),
    routes
})

router.beforeEach(async (to, from, next) => {
    // 初始化认证状态
    await store.dispatch('auth/initializeAuth')

    const isAuthenticated = store.getters['auth/isAuthenticated']

    if (to.meta.guestOnly && isAuthenticated) {
        // 已登录访问游客页 → 跳首页
        next('/')
    } else if (to.meta.requiresAuth && !isAuthenticated) {
        // 未登录访问需认证页 → 跳登录
        next('/login')
    } else {
        // 正常放行
        next()
    }
})

export default router
<template>
  <div class="top-nav">
    <div class="left">
      <el-button
          link
          :icon="collapsed ? 'Expand' : 'Fold'"
          @click="toggleCollapse"
      />
      <el-breadcrumb separator="/">
        <el-breadcrumb-item v-for="item in breadcrumbs" :key="item.path">
          {{ item.meta.title || item.name }}
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>
    <div class="right">
      <el-dropdown>
        <span class="user-info">
          <el-avatar :size="30" :src="user.avatar" />
          <span>{{ user.realName || user.username }}</span>
        </span>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item @click="handleProfile">个人中心</el-dropdown-item>
            <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
  </div>
</template>

<script>
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { useStore } from 'vuex'
import { useRouter } from 'vue-router'

export default {
  props: {
    collapsed: {
      type: Boolean,
      default: false
    }
  },
  emits: ['toggle-collapse'],
  setup(props, { emit }) {
    const store = useStore()
    const route = useRoute()
    const router = useRouter()

    const user = computed(() => store.getters['auth/currentUser'] || {})
    const username = computed(() => store.getters['auth/currentUsername'] || '未知用户')
    const roleName = computed(() => {
      if (store.getters['auth/isAdmin']) return '管理员'
      if (store.getters['auth/isHr']) return '部门经理'
      return '普通员工'
    })
    const breadcrumbs = computed(() => {
      const matched = route.matched.filter(item => item.meta && item.meta.title)
      return matched
    })

    const toggleCollapse = () => {
      emit('toggle-collapse')
    }

    const handleProfile = () => {
      router.push('/profile')
    }

    const handleLogout = async () => {
      try {
        await store.dispatch('auth/logout')
        router.push('/login')
      } catch (error) {
        console.error('退出登录失败', error)
      }
    }

    return {
      user: { username },
      roleName,
      breadcrumbs,
      toggleCollapse,
      handleProfile,
      handleLogout
    }
  }
}
</script>

<style scoped>
.top-nav {
  height: 60px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
}

.left {
  display: flex;
  align-items: center;
}

.left .el-button {
  margin-right: 20px;
  font-size: 18px;
}

.right .user-info {
  display: flex;
  align-items: center;
  cursor: pointer;
}

.right .user-info span {
  margin-left: 10px;
}
</style>
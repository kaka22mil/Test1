<template>
  <div class="profile-container">
    <div class="welcome-card">
      <el-card shadow="hover" class="welcome-content">
        <div class="user-avatar">
          <el-avatar :size="120" :src="user.avatar || 'https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png'" />
          <div class="welcome-message">
            <h1>Welcome, {{ user.username || 'User' }}!</h1>
            <el-tag :type="roleTagType" size="large" effect="dark">
              <el-icon><user-filled /></el-icon>
              {{ roleName }}
            </el-tag>
          </div>
        </div>

        <div class="welcome-footer">
          <p>欢迎使用人力资源管理系统</p>
          <p class="system-time">{{ currentTime }}</p>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script>
import { computed, ref, onMounted, onBeforeUnmount } from 'vue'
import { useStore } from 'vuex'
import { UserFilled } from '@element-plus/icons-vue'

export default {
  components: { UserFilled },
  setup() {
    const store = useStore()
    const currentTime = ref('')

    // 用户信息
    const user = computed(() => store.getters['auth/currentUser'] || {})

    // 角色信息
    const roleName = computed(() => {
      if (store.getters['auth/isAdmin']) return '管理员'
      if (store.getters['auth/isHr']) return '人事管理员'
      return '普通员工'
    })

    const roleTagType = computed(() => {
      if (store.getters['auth/isAdmin']) return 'danger'
      if (store.getters['auth/isHr']) return 'warning'
      return 'success'
    })

    // 更新时间
    const updateTime = () => {
      const now = new Date()
      currentTime.value = now.toLocaleString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit',
        second: '2-digit',
        hour12: false
      })
    }

    let timer
    onMounted(() => {
      updateTime()
      timer = setInterval(updateTime, 1000)
    })

    onBeforeUnmount(() => {
      clearInterval(timer)
    })

    return {
      user,
      roleName,
      roleTagType,
      currentTime
    }
  }
}
</script>

<style scoped>
.profile-container {
  padding: 20px;
  height: calc(100vh - 60px);
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f7fa;
}

.welcome-card {
  width: 100%;
  max-width: 800px;
}

.welcome-content {
  padding: 40px;
  text-align: center;
  border-radius: 12px;
  background: linear-gradient(135deg, #f6f9fc 0%, #eef2f5 100%);
}

.user-avatar {
  display: flex;
  flex-direction: column;
  align-items: center;
  margin-bottom: 30px;
}

.welcome-message {
  margin-top: 20px;
}

.welcome-message h1 {
  font-size: 2.2rem;
  margin-bottom: 15px;
  color: #333;
  font-weight: 500;
}

.el-tag {
  font-size: 1rem;
  padding: 8px 15px;
  border-radius: 20px;
}

.welcome-footer {
  margin-top: 40px;
  color: #666;
  font-size: 0.9rem;
}

.system-time {
  margin-top: 10px;
  font-size: 1rem;
  color: #409eff;
  font-weight: 500;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .welcome-content {
    padding: 30px 20px;
  }

  .welcome-message h1 {
    font-size: 1.8rem;
  }
}
</style>
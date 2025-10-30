<template>
  <div class="sidebar">
    <div class="logo">
      <img src="@/assets/images/logo.png" alt="Logo" />
      <span v-if="!collapsed">人力资源系统</span>
    </div>

    <el-menu
        :default-active="activeMenu"
        :collapse="collapsed"
        router
        background-color="#304156"
        text-color="#bfcbd9"
        active-text-color="#409EFF"
    >
      <el-menu-item index="/">
        <el-icon><home-filled /></el-icon>
        <span>首页</span>
      </el-menu-item>

      <!-- 管理员和HR可以看到部门管理 -->
      <el-menu-item v-if="isAdmin" index="/departments">
        <el-icon><office-building /></el-icon>
        <span>部门管理</span>
      </el-menu-item>

      <!-- 所有用户都可以看到员工管理 -->
      <el-menu-item index="/employees">
        <el-icon><user /></el-icon>
        <span>员工管理</span>
      </el-menu-item>
    </el-menu>
  </div>
</template>
<script>
import { HomeFilled, OfficeBuilding, User } from '@element-plus/icons-vue'
import { computed } from 'vue'
import { useRoute } from 'vue-router'
import { useStore } from 'vuex'

export default {
  components: { HomeFilled, OfficeBuilding, User },
  props: {
    collapsed: {
      type: Boolean,
      default: false
    }
  },
  setup() {
    const route = useRoute()
    const store = useStore()

    const activeMenu = computed(() => route.path)

    const isAdmin = computed(() => store.getters['auth/isAdmin'])
    const isHr = computed(() => store.getters['auth/isHr'])

    return {
      activeMenu,
      isAdmin,
      isHr
    }
  }
}
</script>

<style scoped>
.sidebar {
  height: 100vh;
  background-color: #304156;
  transition: width 0.3s;
  overflow: hidden;
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 10px;
  color: white;
  font-size: 18px;
  font-weight: bold;
}

.logo img {
  width: 30px;
  height: 30px;
  margin-right: 10px;
}

.el-menu {
  border-right: none;
}

.el-menu:not(.el-menu--collapse) {
  width: 220px;
}
</style>
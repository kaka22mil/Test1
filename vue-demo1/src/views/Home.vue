<template>
  <div class="layout">
    <sidebar :collapsed="collapsed" />
    <div class="main-container">
      <top-nav :collapsed="collapsed" @toggle-collapse="toggleCollapse" />
      <div class="main-content">
        <img
            v-if="$route.name === 'Home'"
            :src="welcomeImg"
            alt="欢迎图片"
            class="welcome-image"
        >
        <router-view />
      </div>
    </div>
  </div>
</template>

<script>
import { ref } from 'vue'
import Sidebar from '@/components/Layout/Sidebar.vue'
import TopNav from '@/components/Layout/TopNav.vue'
import welcomeImg from '@/assets/images/welcome.jpg'
export default {
  components: { Sidebar, TopNav },
  setup() {
    const collapsed = ref(false)

    const toggleCollapse = () => {
      collapsed.value = !collapsed.value
    }

    return {
      collapsed,
      toggleCollapse,
      welcomeImg
    }
  }
}
</script>

<style scoped>
.layout {
  display: flex;
  height: 100vh;
  overflow: hidden;
}

.main-container {
  flex: 1;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.main-content {
  flex: 1;
  padding: 20px;
  overflow: auto;
  background-color: #f0f2f5;
}
.welcome-image {
  max-width: 100%;
  height: auto;
  display: block;
  margin: 0 auto 20px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}
</style>
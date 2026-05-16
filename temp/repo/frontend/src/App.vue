<template>
  <div class="app-container">
    <nav class="navbar glass">
      <div class="container">
        <div class="navbar-content">
          <div class="navbar-brand">
            <el-icon :size="28" class="brand-icon"><Operation /></el-icon>
            <h1 class="brand-title gradient-text">智能翻译助手</h1>
          </div>
          
          <div class="navbar-menu">
            <router-link to="/" class="nav-link">
              <el-icon><ChatLineSquare /></el-icon>
              <span>翻译</span>
            </router-link>
            <router-link to="/history" class="nav-link">
              <el-icon><Clock /></el-icon>
              <span>历史</span>
            </router-link>
            <router-link to="/config/llm" class="nav-link">
              <el-icon><Setting /></el-icon>
              <span>LLM配置</span>
            </router-link>
            <router-link to="/config/prompts" class="nav-link">
              <el-icon><EditPen /></el-icon>
              <span>提示词</span>
            </router-link>
          </div>
        </div>
      </div>
    </nav>

    <main class="main-content">
      <router-view v-slot="{ Component }">
        <transition name="fade" mode="out-in">
          <component :is="Component" />
        </transition>
      </router-view>
    </main>
  </div>
</template>

<script setup>
</script>

<style scoped>
.app-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.navbar {
  position: sticky;
  top: 0;
  z-index: 100;
  padding: 1rem 0;
  box-shadow: var(--shadow-md);
}

.navbar-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.navbar-brand {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.brand-icon {
  color: var(--primary-color);
  animation: pulse 2s ease-in-out infinite;
}

.brand-title {
  font-size: 1.5rem;
  font-weight: 700;
  margin: 0;
}

.navbar-menu {
  display: flex;
  gap: 0.5rem;
}

.nav-link {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.75rem 1rem;
  border-radius: var(--radius-md);
  text-decoration: none;
  color: var(--text-secondary);
  transition: all var(--transition-normal);
  font-weight: 500;
  white-space: nowrap;
}

.nav-link:hover {
  color: var(--text-primary);
  background: rgba(99, 102, 241, 0.1);
  transform: translateY(-2px);
}

.nav-link.router-link-active {
  color: var(--primary-color);
  background: rgba(99, 102, 241, 0.15);
}

.main-content {
  flex: 1;
  padding: 2rem;
  max-width: 100%;
  width: 100%;
}

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease, transform 0.3s ease;
}

.fade-enter-from {
  opacity: 0;
  transform: translateY(20px);
}

.fade-leave-to {
  opacity: 0;
  transform: translateY(-20px);
}

@media (max-width: 768px) {
  .navbar-content {
    flex-direction: column;
    gap: 1rem;
  }

  .navbar-menu {
    width: 100%;
    justify-content: space-around;
    gap: 0.25rem;
  }

  .nav-link {
    padding: 0.5rem 0.75rem;
    font-size: 0.875rem;
  }

  .brand-title {
    font-size: 1.25rem;
  }

  .main-content {
    padding: 1rem;
  }
}
</style>

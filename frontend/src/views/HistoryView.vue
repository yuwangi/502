<template>
  <div class="history-view fade-in">
    <div class="view-header">
      <h2 class="view-title gradient-text">翻译历史 · Translation History</h2>
      <p class="view-subtitle">查看和管理您的翻译记录</p>
    </div>

    <el-card class="history-card glass">
      <template #header>
        <div class="card-header">
          <span>共 {{ historyList.length }} 条记录</span>
          <el-button 
            type="danger" 
            size="small"
            @click="handleClearAll"
            :icon="Delete"
            v-if="historyList.length > 0"
          >
            清空全部
          </el-button>
        </div>
      </template>

      <div v-if="loading" class="loading-container">
        <el-icon class="is-loading" :size="40"><Loading /></el-icon>
        <p>加载中...</p>
      </div>

      <el-empty 
        v-else-if="historyList.length === 0" 
        description="暂无翻译记录"
      />

      <div v-else class="history-list">
        <div 
          v-for="item in historyList" 
          :key="item.id"
          class="history-item glass hover-lift"
        >
          <div class="history-header">
            <div class="language-info">
              <span>{{ getLanguageName(item.sourceLanguage) }}</span>
              <el-icon><Right /></el-icon>
              <span>{{ getLanguageName(item.targetLanguage) }}</span>
            </div>
            <div class="history-actions">
              <span class="timestamp">{{ formatTime(item.timestamp) }}</span>
              <el-button 
                type="danger" 
                size="small"
                text
                @click="handleDelete(item.id)"
                :icon="Delete"
              >
                删除
              </el-button>
            </div>
          </div>

          <div class="history-content">
            <div class="content-section">
              <div class="section-label">原文</div>
              <div class="section-text">{{ item.originalText }}</div>
            </div>
            <div class="content-divider"></div>
            <div class="content-section">
              <div class="section-label">译文</div>
              <div class="section-text">{{ item.translatedText }}</div>
            </div>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Delete, Loading, Right } from '@element-plus/icons-vue'
import { getHistory, deleteHistoryItem, clearHistory } from '@/api/history'
import { getLanguageName } from '@/utils/constants'

const historyList = ref([])
const loading = ref(false)

const loadHistory = async () => {
  loading.value = true
  try {
    historyList.value = await getHistory()
  } catch (error) {
    console.error('Failed to load history:', error)
    ElMessage.error('加载历史记录失败')
  } finally {
    loading.value = false
  }
}

const handleDelete = async (id) => {
  try {
    await ElMessageBox.confirm('确认删除这条记录吗？', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await deleteHistoryItem(id)
    ElMessage.success('删除成功')
    loadHistory()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('Failed to delete:', error)
      ElMessage.error('删除失败')
    }
  }
}

const handleClearAll = async () => {
  try {
    await ElMessageBox.confirm('确认清空所有历史记录吗？此操作不可恢复！', '警告', {
      confirmButtonText: '确认清空',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await clearHistory()
    ElMessage.success('已清空所有记录')
    loadHistory()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('Failed to clear history:', error)
      ElMessage.error('清空失败')
    }
  }
}

const formatTime = (timestamp) => {
  const date = new Date(timestamp)
  return date.toLocaleString('zh-CN', {
    year: 'numeric',
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}

onMounted(() => {
  loadHistory()
})
</script>

<style scoped>
.history-view {
  max-width: 1200px;
  margin: 0 auto;
}
:deep(.el-card__header) {
  border: none !important;
  background: transparent;
}

.view-header {
  text-align: center;
  margin-bottom: 2rem;
}

.view-title {
  font-size: 2.5rem;
  font-weight: 700;
  margin-bottom: 0.5rem;
}

.view-subtitle {
  color: var(--text-secondary);
  font-size: 1.1rem;
}

.history-card {
  border-radius: var(--radius-xl);
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: 600;
}

.loading-container {
  text-align: center;
  padding: 3rem;
  color: var(--text-secondary);
}

.loading-container p {
  margin-top: 1rem;
}

.history-list {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.history-item {
  padding: 1.5rem;
  border-radius: var(--radius-lg);
  transition: all var(--transition-normal);
}

.history-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1rem;
}

.language-info {
  display: flex;
  align-items: center;
  gap: 0.5rem;
}

.history-actions {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.timestamp {
  font-size: 0.875rem;
  color: var(--text-muted);
}

.history-content {
  display: grid;
  grid-template-columns: 1fr auto 1fr;
  gap: 1.5rem;
}

.content-section {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.section-label {
  font-size: 0.875rem;
  font-weight: 600;
  color: var(--primary-color);
}

.section-text {
  color: var(--text-primary);
  line-height: 1.6;
}

.content-divider {
  width: 1px;
  background: var(--border-color);
}

@media (max-width: 768px) {
  .history-view {
    max-width: 100%;
    padding: 0;
  }

  .view-title {
    font-size: 1.75rem;
  }

  .view-subtitle {
    font-size: 0.95rem;
  }

  .history-card {
    padding: 0.5rem;
  }

  .history-item {
    padding: 1rem;
  }

  .history-content {
    grid-template-columns: 1fr;
  }

  .content-divider {
    display: none;
  }

  .history-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 0.75rem;
  }

  .language-info {
    flex-wrap: wrap;
    max-width: 100%;
  }

  .language-info .el-tag {
    max-width: calc(50% - 1rem);
    overflow: hidden;
    text-overflow: ellipsis;
    white-space: nowrap;
  }

  .history-actions {
    width: 100%;
    justify-content: space-between;
  }

  .timestamp {
    font-size: 0.8rem;
  }
}
</style>

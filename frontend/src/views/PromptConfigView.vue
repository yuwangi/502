<template>
  <div class="prompt-config-view fade-in">
    <div class="view-header">
      <h2 class="view-title gradient-text">提示词配置 · Prompt Configuration</h2>
      <p class="view-subtitle">自定义翻译提示词模板</p>
    </div>

    <el-card class="prompt-card glass hover-lift">
      <el-form :model="promptForm" label-position="top">
        <el-form-item>
          <template #label>
            <span class="form-label">系统提示词</span>
            <span class="form-hint">定义翻译助手的角色和行为</span>
          </template>
          <el-input
            v-model="promptForm.systemPrompt"
            type="textarea"
            :rows="6"
            placeholder="你是一个专业的翻译助手..."
          />
        </el-form-item>

        <el-form-item>
          <template #label>
            <span class="form-label">用户提示词模板</span>
            <span class="form-hint">
              使用变量: {sourceLanguage}, {targetLanguage}, {text}
            </span>
          </template>
          <el-input
            v-model="promptForm.userPromptTemplate"
            type="textarea"
            :rows="4"
            placeholder="将以下文本从 {sourceLanguage} 翻译成 {targetLanguage}:\n\n{text}"
          />
        </el-form-item>

        <el-alert
          title="提示"
          type="info"
          :closable="false"
          class="mb-3"
        >
          <p>• 系统提示词定义 AI 助手的角色和总体行为</p>
          <p>• 用户提示词模板用于构建具体的翻译请求</p>
          <p>• 变量会在翻译时自动替换为实际值</p>
        </el-alert>

        <el-form-item>
          <div class="button-group">
            <el-button 
              type="primary" 
              @click="savePrompt" 
              :loading="saving"
              :icon="Select"
            >
              保存配置
            </el-button>
            <el-button 
              @click="loadPrompt"
              :icon="Refresh"
            >
              重新加载
            </el-button>
            <el-button 
              @click="resetToDefault"
              :icon="RefreshLeft"
            >
              恢复默认
            </el-button>
          </div>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { Select, Refresh, RefreshLeft } from '@element-plus/icons-vue'
import { getPromptTemplate, savePromptTemplate } from '@/api/config'

const promptForm = ref({
  systemPrompt: '',
  userPromptTemplate: ''
})

const saving = ref(false)

const defaultPrompt = {
  systemPrompt: 'You are a professional translator. Your task is to accurately translate text from one language to another while preserving the meaning, tone, and style. Only return the translated text without any additional explanations.',
  userPromptTemplate: 'Translate the following text from {sourceLanguage} to {targetLanguage}:\n\n{text}'
}

const loadPrompt = async () => {
  try {
    const template = await getPromptTemplate()
    promptForm.value = template
  } catch (error) {
    console.error('Failed to load prompt:', error)
    ElMessage.error('加载提示词失败')
  }
}

const savePrompt = async () => {
  if (!promptForm.value.systemPrompt || !promptForm.value.userPromptTemplate) {
    ElMessage.warning('请填写完整的提示词模板')
    return
  }

  saving.value = true
  try {
    await savePromptTemplate(promptForm.value)
    ElMessage.success('提示词配置已保存')
  } catch (error) {
    console.error('Failed to save prompt:', error)
    ElMessage.error('保存失败')
  } finally {
    saving.value = false
  }
}

const resetToDefault = () => {
  promptForm.value = { ...defaultPrompt }
  ElMessage.info('已恢复默认提示词')
}

onMounted(() => {
  loadPrompt()
})
</script>

<style scoped>
.prompt-config-view {
  max-width: 900px;
  margin: 0 auto;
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

.prompt-card {
  border-radius: var(--radius-xl);
  padding: 1.5rem;
}

.form-label {
  font-weight: 600;
  font-size: 1rem;
  color: var(--text-primary);
  display: block;
  margin-bottom: 0.25rem;
}

.form-hint {
  font-size: 0.875rem;
  color: var(--text-muted);
  display: block;
}

.button-group {
  display: flex;
  gap: 1rem;
  margin: 0;
}

:deep(.el-textarea__inner) {
  font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
  font-size: 0.95rem;
  line-height: 1.6;
}

:deep(.el-alert p) {
  margin: 0.25rem 0;
  font-size: 0.9rem;
}

@media (max-width: 768px) {
  .prompt-config-view {
    max-width: 100%;
    padding: 0;
  }

  .view-title {
    font-size: 1.75rem;
  }

  .view-subtitle {
    font-size: 0.95rem;
  }

  .prompt-card {
    padding: 1rem;
  }

  .button-group {
    flex-direction: column;
    width: 100%;
  }

  .button-group .el-button {
    width: 100%;
    margin: 0;
  }

  :deep(.el-textarea__inner) {
    font-size: 0.875rem;
  }

  :deep(.el-alert) {
    font-size: 0.875rem;
  }
}

</style>

<template>
  <div class="config-view fade-in">
    <div class="view-header">
      <h2 class="view-title gradient-text">LLM 配置 · LLM Configuration</h2>
      <p class="view-subtitle">配置大语言模型连接参数</p>
    </div>

    <el-card class="config-card glass hover-lift">
      <el-form :model="configForm" label-width="150px" label-position="left">
        <el-form-item label="API 端点">
          <el-input 
            v-model="configForm.apiEndpoint" 
            placeholder="https://api.openai.com/v1/chat/completions"
          />
          <div class="form-hint">支持 OpenAI 或兼容的 API 端点</div>
        </el-form-item>

        <el-form-item label="API 密钥">
          <el-input 
            v-model="configForm.apiKey" 
            type="password"
            show-password
            placeholder="sk-..."
          />
          <div class="form-hint">您的 API 密钥将安全存储在本地</div>
        </el-form-item>

        <el-form-item label="模型名称">
          <el-input 
            v-model="configForm.modelName" 
            placeholder="gpt-3.5-turbo"
          />
          <div class="form-hint">例如: gpt-3.5-turbo, gpt-4, 或其他兼容模型</div>
        </el-form-item>

        <el-form-item label="温度">
          <el-slider 
            v-model="configForm.temperature" 
            :min="0" 
            :max="2" 
            :step="0.1"
            show-input
          />
          <div class="form-hint">控制输出的随机性 (0 = 确定性, 2 = 更随机)</div>
        </el-form-item>

        <el-form-item label="最大令牌数">
          <el-input-number 
            v-model="configForm.maxTokens" 
            :min="100" 
            :max="4000"
            :step="100"
          />
          <div class="form-hint">单次请求的最大令牌数量</div>
        </el-form-item>

        <el-form-item label="Top P">
          <el-slider 
            v-model="configForm.topP" 
            :min="0" 
            :max="1" 
            :step="0.1"
            show-input
          />
        </el-form-item>

        <el-form-item label="频率惩罚">
          <el-slider 
            v-model="configForm.frequencyPenalty" 
            :min="0" 
            :max="2" 
            :step="0.1"
            show-input
          />
        </el-form-item>

        <el-form-item label="存在惩罚">
          <el-slider 
            v-model="configForm.presencePenalty" 
            :min="0" 
            :max="2" 
            :step="0.1"
            show-input
          />
        </el-form-item>

        <el-form-item>
          <div class="button-group">
            <el-button 
              type="primary" 
              @click="saveConfig" 
              :loading="saving"
              :icon="Select"
            >
              保存配置
            </el-button>
            <el-button 
              @click="loadConfig"
              :icon="Refresh"
            >
              重新加载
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
import { Select, Refresh } from '@element-plus/icons-vue'
import { getLLMConfig, saveLLMConfig } from '@/api/config'

const configForm = ref({
  apiEndpoint: '',
  apiKey: '',
  modelName: '',
  temperature: 0.3,
  maxTokens: 2000,
  topP: 1.0,
  frequencyPenalty: 0.0,
  presencePenalty: 0.0
})

const saving = ref(false)

const loadConfig = async () => {
  try {
    const config = await getLLMConfig()
    configForm.value = config
  } catch (error) {
    console.error('Failed to load config:', error)
    ElMessage.error('加载配置失败')
  }
}

const saveConfig = async () => {
  saving.value = true
  try {
    await saveLLMConfig(configForm.value)
    ElMessage.success('配置已保存')
  } catch (error) {
    console.error('Failed to save config:', error)
    ElMessage.error('保存配置失败')
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  loadConfig()
})
</script>

<style scoped>
.config-view {
  max-width: 800px;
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

.config-card {
  border-radius: var(--radius-xl);
  padding: 1.5rem;
}

.form-hint {
  font-size: 0.875rem;
  color: var(--text-muted);
  margin-top: 0.25rem;
}

.button-group {
  display: flex;
  gap: 1rem;
  margin: 0;
}

:deep(.el-form-item__label) {
  color: var(--text-primary);
  font-weight: 500;
}

:deep(.el-slider__runway) {
  background-color: var(--bg-tertiary);
}

:deep(.el-slider__bar) {
  background: linear-gradient(90deg, var(--primary-color) 0%, var(--secondary-color) 100%);
}

@media (max-width: 768px) {
  .config-view {
    max-width: 100%;
    padding: 0;
  }

  .view-title {
    font-size: 1.75rem;
  }

  .view-subtitle {
    font-size: 0.95rem;
  }

  .config-card {
    padding: 1rem;
  }

  :deep(.el-form) {
    width: 100%;
  }

  :deep(.el-form-item) {
    flex-direction: column;
    align-items: flex-start;
  }

  :deep(.el-form-item__label) {
    width: 100% !important;
    text-align: left !important;
    margin-bottom: 0.5rem;
  }

  :deep(.el-form-item__content) {
    width: 100%;
    margin-left: 0 !important;
  }

  :deep(.el-slider) {
    width: 100%;
  }

  .button-group {
    flex-direction: column;
    width: 100%;
  }

  .button-group .el-button {
    width: 100%;
    margin: 0;
  }
}
</style>

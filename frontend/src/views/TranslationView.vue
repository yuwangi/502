<template>
  <div class="translation-view fade-in">
    <div class="view-header">
      <h2 class="view-title gradient-text">智能翻译 · AI Translation</h2>
      <p class="view-subtitle">支持多语言翻译，由大模型提供支持</p>
    </div>

    <div class="translation-container glass hover-lift">
      <div class="language-selector-row">
        <el-select 
          v-model="sourceLanguage" 
          placeholder="源语言" 
          filterable
          class="language-select"
        >
          <el-option
            v-for="lang in availableLanguages"
            :key="lang.code"
            :label="`${lang.nativeName} (${lang.name})`"
            :value="lang.code"
          />
        </el-select>

        <el-button 
          circle 
          @click="swapLanguages"
          :icon="Switch"
          class="swap-btn"
        />

        <el-select 
          v-model="targetLanguage" 
          placeholder="目标语言"
          filterable
          class="language-select"
        >
          <el-option
            v-for="lang in availableLanguages"
            :key="lang.code"
            :label="`${lang.nativeName} (${lang.name})`"
            :value="lang.code"
          />
        </el-select>
      </div>

      <div class="text-areas-row">
        <div class="text-area-container">
          <div class="text-area-header">
            <span class="text-area-label">原文</span>
            <span class="char-count">{{ sourceText.length }} 字符</span>
          </div>
          <el-input
            v-model="sourceText"
            type="textarea"
            :rows="12"
            placeholder="输入需要翻译的文本..."
            class="translation-textarea"
          />
        </div>

        <div class="text-area-container">
          <div class="text-area-header">
            <span class="text-area-label">译文</span>
            <el-button 
              v-if="translatedText"
              size="small"
              @click="copyTranslation"
              :icon="CopyDocument"
            >
              复制
            </el-button>
          </div>
          <el-input
            v-model="translatedText"
            type="textarea"
            :rows="12"
            readonly
            placeholder="翻译结果将显示在这里..."
            class="translation-textarea"
            :loading="loading"
          />
        </div>
      </div>

      <div class="action-row">
        <el-button 
          type="primary" 
          size="large"
          @click="handleTranslate"
          :loading="loading"
          :disabled="!sourceText || !sourceLanguage || !targetLanguage"
          :icon="Promotion"
        >
          {{ loading ? '翻译中...' : '开始翻译' }}
        </el-button>

        <el-button 
          size="large"
          @click="clearAll"
          :icon="Delete"
        >
          清空
        </el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { Switch, Promotion, Delete, CopyDocument } from '@element-plus/icons-vue'
import { translate } from '@/api/translation'
import { LANGUAGES } from '@/utils/constants'

const sourceLanguage = ref('en')
const targetLanguage = ref('zh')
const sourceText = ref('')
const translatedText = ref('')
const loading = ref(false)

const availableLanguages = LANGUAGES

const swapLanguages = () => {
  [sourceLanguage.value, targetLanguage.value] = [targetLanguage.value, sourceLanguage.value];
  [sourceText.value, translatedText.value] = [translatedText.value, sourceText.value]
}

const handleTranslate = async () => {
  if (!sourceText.value.trim()) {
    ElMessage.warning('请输入需要翻译的文本')
    return
  }

  loading.value = true
  translatedText.value = ''

  try {
    const response = await translate({
      sourceLanguage: sourceLanguage.value,
      targetLanguage: targetLanguage.value,
      text: sourceText.value
    })

    translatedText.value = response.translatedText
    ElMessage.success('翻译成功！')
  } catch (error) {
    console.error('Translation error:', error)
    
    if (error.response?.status === 400) {
      ElMessage.error('请先配置 LLM API 密钥')
    } else {
      ElMessage.error('翻译失败，请检查配置或稍后重试')
    }
  } finally {
    loading.value = false
  }
}

const copyTranslation = () => {
  navigator.clipboard.writeText(translatedText.value)
  ElMessage.success('已复制到剪贴板')
}

const clearAll = () => {
  sourceText.value = ''
  translatedText.value = ''
}
</script>

<style scoped>
.translation-view {
  max-width: 1200px;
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

.translation-container {
  padding: 2rem;
  border-radius: var(--radius-xl);
  animation: fadeIn 0.5s ease-out;
}

.language-selector-row {
  display: flex;
  gap: 1rem;
  align-items: center;
  margin-bottom: 1.5rem;
}

.language-select {
  flex: 1;
}

.swap-btn {
  background: linear-gradient(135deg, var(--primary-color) 0%, var(--secondary-color) 100%);
  border: none;
  color: #a5f3fc;
  transition: all var(--transition-normal);
}

.swap-btn:hover {
  transform: rotate(180deg) scale(1.1);
}

.text-areas-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 1.5rem;
  margin-bottom: 1.5rem;
}

.text-area-container {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.text-area-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.text-area-label {
  font-weight: 600;
  color: var(--text-primary);
  font-size: 1rem;
}

.char-count {
  font-size: 0.875rem;
  color: var(--text-muted);
}

.translation-textarea :deep(.el-textarea__inner) {
  font-size: 1rem;
  line-height: 1.8;
  border-radius: var(--radius-md);
}

.action-row {
  display: flex;
  gap: 1rem;
  justify-content: center;
  margin: 0;
}

.action-row .el-button {
  min-width: 150px;
  margin: 0;
}

@media (max-width: 768px) {
  .translation-view {
    max-width: 100%;
    padding: 0;
  }

  .view-title {
    font-size: 1.75rem;
  }

  .view-subtitle {
    font-size: 0.95rem;
  }

  .translation-container {
    padding: 1rem;
  }

  .text-areas-row {
    grid-template-columns: 1fr;
    gap: 1rem;
  }

  .language-selector-row {
    flex-direction: column;
    gap: 0.75rem;
  }

  .language-select {
    width: 100%;
  }

  .swap-btn {
    transform: rotate(90deg);
  }

  .swap-btn:hover {
    transform: rotate(270deg) scale(1.1);
  }

  .action-row {
    flex-direction: column;
    width: 100%;
  }

  .action-row .el-button {
    width: 100%;
    min-width: auto;
  }

  .translation-textarea :deep(.el-textarea__inner) {
    font-size: 0.95rem;
  }
}

</style>

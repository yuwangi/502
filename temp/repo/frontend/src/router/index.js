import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Translation',
    component: () => import('../views/TranslationView.vue'),
    meta: { title: '翻译 - Translation' }
  },
  {
    path: '/config/llm',
    name: 'LLMConfig',
    component: () => import('../views/LLMConfigView.vue'),
    meta: { title: 'LLM配置 - LLM Config' }
  },
  {
    path: '/config/prompts',
    name: 'PromptConfig',
    component: () => import('../views/PromptConfigView.vue'),
    meta: { title: '提示词配置 - Prompt Config' }
  },
  {
    path: '/history',
    name: 'History',
    component: () => import('../views/HistoryView.vue'),
    meta: { title: '历史记录 - History' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title || '智能翻译助手'
  next()
})

export default router

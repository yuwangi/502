import api from './request'

export const getLLMConfig = () => {
  return api.get('/config/llm')
}

export const saveLLMConfig = (config) => {
  return api.post('/config/llm', config)
}

export const getPromptTemplate = () => {
  return api.get('/config/prompts')
}

export const savePromptTemplate = (template) => {
  return api.post('/config/prompts', template)
}

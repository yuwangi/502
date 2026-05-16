import api from './request'

export const getHistory = () => {
  return api.get('/history')
}

export const deleteHistoryItem = (id) => {
  return api.delete(`/history/${id}`)
}

export const clearHistory = () => {
  return api.delete('/history')
}

import api from './request'

export const translate = (data) => {
  return api.post('/translate', data)
}

import axios from 'axios'
const api = axios.create({ baseURL: 'http://localhost:8080/api', timeout: 10000 })
api.interceptors.response.use(r => r, e => Promise.reject(e?.response?.data || { error_code: 500, msg: '网络错误' }))
export default api
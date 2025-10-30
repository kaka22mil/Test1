import api from '@/utils/request'

export const getDepartments = (params) => api.get('/departments', { params })
export const getDepartment = id => api.get(`/departments/${id}`)
export const createDepartment = department => api.post('/departments', department)
export const updateDepartment = (id, department) => api.put(`/departments/${id}`, department)
export const deleteDepartment = id => api.delete(`/departments/${id}`)
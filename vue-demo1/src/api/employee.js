import api from '@/utils/request'

export const getEmployees = (params) => api.get('/employees', { params })
export const getEmployee = id => api.get(`/employees/${id}`)
export const createEmployee = employee => api.post('/employees', employee)
export const updateEmployee = (id, employee) => api.put(`/employees/${id}`, employee)
export const deleteEmployee = id => api.delete(`/employees/${id}`)
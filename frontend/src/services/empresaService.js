import { api } from 'boot/axios';

export const empresaService = {
  getAll: () => api.get('/empresas'),
  getById: (nit) => api.get(`/empresas/${nit}`),
  create: (data) => api.post('/empresas', data),
  update: (nit, data) => api.put(`/empresas/${nit}`, data),
  delete: (nit) => api.delete(`/empresas/${nit}`),
};

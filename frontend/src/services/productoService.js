import { api } from 'boot/axios';

export const productoService = {
  getAll: () => api.get('/productos'),
  getById: (codigo) => api.get(`/productos/${codigo}`),
  create: (data) => api.post('/productos', data),
  update: (codigo, data) => api.put(`/productos/${codigo}`, data),
  delete: (codigo) => api.delete(`/productos/${codigo}`),
};

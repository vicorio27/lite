import { api } from 'boot/axios';

export const usuarioService = {
  getAll: () => api.get('/usuarios'),
  create: (data) => api.post('/usuarios', data),
  delete: (id) => api.delete(`/usuarios/${id}`),
};

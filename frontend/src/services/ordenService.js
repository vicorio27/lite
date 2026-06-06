import { api } from 'boot/axios';

export const ordenService = {
  getAll: () => api.get('/ordenes'),
  create: (data) => api.post('/ordenes', data),
};

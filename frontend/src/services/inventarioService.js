import { api } from 'boot/axios';

export const inventarioService = {
  getAll: () => api.get('/inventario'),
  create: (data) => api.post('/inventario', data),
  downloadPdf: () => api.get('/inventario/pdf', { responseType: 'blob' }),
  sendEmail: (data) => api.post('/inventario/enviar-email', data),
};

import { api } from 'boot/axios';

export const authService = {
  login: (credentials) => api.post('/auth/login', credentials),
};

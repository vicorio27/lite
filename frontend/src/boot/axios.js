import { boot } from 'quasar/wrappers';
import axios from 'axios';

const isServer = typeof window === 'undefined';

const baseURL = import.meta.env.VITE_API_URL ||
  (isServer ? process.env.API_URL : undefined) ||
  '/api/v1';

const api = axios.create({
  baseURL,
  headers: {
    'Content-Type': 'application/json',
  },
});

api.interceptors.request.use((config) => {
  if (!isServer) {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
  }
  return config;
});

api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && (error.response.status === 401 || error.response.status === 403)) {
      if (!isServer) {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        window.location.href = '#/login';
      }
    }
    return Promise.reject(error);
  }
);

export default boot(({ app }) => {
  app.config.globalProperties.$axios = axios;
  app.config.globalProperties.$api = api;
});

export { api };

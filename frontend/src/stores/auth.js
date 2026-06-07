import { defineStore } from 'pinia';
import { ref, computed } from 'vue';

const isClient = typeof window !== 'undefined';

export const useAuthStore = defineStore('auth', () => {
  const token = ref(isClient ? (localStorage.getItem('token') || null) : null);
  const user = ref(isClient ? JSON.parse(localStorage.getItem('user') || 'null') : null);

  const isAuthenticated = computed(() => !!token.value);
  const isAdmin = computed(() => user.value?.rol === 'ADMIN');

  const setAuth = (authData) => {
    token.value = authData.token;
    user.value = { correo: authData.correo, rol: authData.rol };
    if (isClient) {
      localStorage.setItem('token', authData.token);
      localStorage.setItem('user', JSON.stringify(user.value));
    }
  };

  const logout = () => {
    token.value = null;
    user.value = null;
    if (isClient) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
    }
  };

  return { token, user, isAuthenticated, isAdmin, setAuth, logout };
});

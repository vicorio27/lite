import { defineStore } from 'pinia';
import { ref, computed } from 'vue';

export const useAuthStore = defineStore('auth', () => {
  const token = ref(localStorage.getItem('token') || null);
  const user = ref(JSON.parse(localStorage.getItem('user') || 'null'));

  const isAuthenticated = computed(() => !!token.value);
  const isAdmin = computed(() => user.value?.rol === 'ADMIN');

  const setAuth = (authData) => {
    token.value = authData.token;
    user.value = { correo: authData.correo, rol: authData.rol };
    localStorage.setItem('token', authData.token);
    localStorage.setItem('user', JSON.stringify(user.value));
  };

  const logout = () => {
    token.value = null;
    user.value = null;
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  };

  return { token, user, isAuthenticated, isAdmin, setAuth, logout };
});

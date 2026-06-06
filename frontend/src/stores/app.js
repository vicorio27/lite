import { defineStore } from 'pinia';
import { ref } from 'vue';

export const useAppStore = defineStore('app', () => {
  const loading = ref(false);
  const sidebarOpen = ref(true);

  const setLoading = (value) => {
    loading.value = value;
  };

  const toggleSidebar = () => {
    sidebarOpen.value = !sidebarOpen.value;
  };

  return { loading, sidebarOpen, setLoading, toggleSidebar };
});

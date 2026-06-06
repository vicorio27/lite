import { route } from 'quasar/wrappers';
import { createRouter, createWebHashHistory } from 'vue-router';
import routes from './routes';
import { useAuthStore } from 'stores/auth';

export default route(function () {
  const router = createRouter({
    scrollBehavior: () => ({ left: 0, top: 0 }),
    routes,
    history: createWebHashHistory(),
  });

  router.beforeEach((to, from, next) => {
    const authStore = useAuthStore();
    if (!to.meta.public && !authStore.isAuthenticated) {
      next('/login');
    } else if (to.meta.admin && !authStore.isAdmin) {
      next('/');
    } else {
      next();
    }
  });

  return router;
});

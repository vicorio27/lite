import MainLayout from 'layouts/MainLayout.vue';
import DashboardPage from 'pages/DashboardPage.vue';
import { empresaService } from 'services/empresaService';
import { productoService } from 'services/productoService';
import { inventarioService } from 'services/inventarioService';

const routes = [
  {
    path: '/login',
    component: () => import('pages/LoginPage.vue'),
    meta: { public: true },
  },
  {
    path: '/',
    component: MainLayout,
    children: [
      {
        path: '',
        component: DashboardPage,
        meta: { title: 'Dashboard' },
        beforeEnter: async (to) => {
          try {
            const [empRes, prodRes, invRes] = await Promise.all([
              empresaService.getAll(),
              productoService.getAll(),
              inventarioService.getAll(),
            ]);
            to.meta.preloaded = {
              empresas: empRes.data,
              productos: prodRes.data,
              inventario: invRes.data,
            };
          } catch {
            to.meta.preloaded = { empresas: [], productos: [], inventario: [] };
          }
        },
      },
      { path: 'empresas', component: () => import('pages/EmpresaPage.vue'), meta: { title: 'Empresas' } },
      { path: 'productos', component: () => import('pages/ProductoPage.vue'), meta: { title: 'Productos' } },
      { path: 'inventario', component: () => import('pages/InventarioPage.vue'), meta: { title: 'Inventario' } },
      { path: 'categorias', component: () => import('pages/CategoriaPage.vue'), meta: { title: 'Categorías' } },
      { path: 'clientes', component: () => import('pages/ClientePage.vue'), meta: { title: 'Clientes' } },
      { path: 'ordenes', component: () => import('pages/OrdenPage.vue'), meta: { title: 'Órdenes' } },
      { path: 'usuarios', component: () => import('pages/UsuarioPage.vue'), meta: { title: 'Usuarios', admin: true } },
    ],
  },
  {
    path: '/:catchAll(.*)*',
    component: () => import('pages/ErrorNotFound.vue'),
  },
];

export default routes;

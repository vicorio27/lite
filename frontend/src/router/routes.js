const routes = [
  {
    path: '/login',
    component: () => import('pages/LoginPage.vue'),
    meta: { public: true },
  },
  {
    path: '/',
    component: () => import('layouts/MainLayout.vue'),
    children: [
      { path: '', component: () => import('pages/DashboardPage.vue'), meta: { title: 'Dashboard' } },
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

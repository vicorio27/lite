<template>
  <q-layout view="hHh LpR fFf">
    <q-header elevated class="bg-primary text-white">
      <q-toolbar>
        <q-btn dense flat round icon="menu" @click="toggleLeftDrawer" />
        <q-toolbar-title>
          <q-avatar icon="business" color="white" text-color="primary" class="q-mr-sm" />
          Lite Thinking
        </q-toolbar-title>
        <q-space />
        <div class="q-mr-md">
          <q-chip v-if="authStore.user" color="secondary" text-color="white" icon="person">
            {{ authStore.user.correo }}
          </q-chip>
        </div>
        <q-btn flat round icon="logout" @click="logout" title="Cerrar sesión">
          <q-tooltip>Cerrar sesión</q-tooltip>
        </q-btn>
      </q-toolbar>
    </q-header>

    <q-drawer show-if-above v-model="leftDrawerOpen" side="left" bordered class="bg-grey-1">
      <q-list>
        <q-item-label header class="text-primary text-bold">Menú</q-item-label>
        <q-item v-for="item in menuItems" :key="item.to" clickable v-ripple :to="item.to" exact active-class="bg-primary text-white">
          <q-item-section avatar>
            <q-icon :name="item.icon" />
          </q-item-section>
          <q-item-section>{{ item.label }}</q-item-section>
        </q-item>
      </q-list>
    </q-drawer>

    <q-page-container>
      <router-view />
    </q-page-container>
  </q-layout>
</template>

<script setup>
import { ref } from 'vue';
import { useRouter } from 'vue-router';
import { useAuthStore } from 'stores/auth';
import { useQuasar } from 'quasar';

const $q = useQuasar();
const router = useRouter();
const authStore = useAuthStore();
const leftDrawerOpen = ref(true);

const menuItems = [
  { to: '/', label: 'Dashboard', icon: 'dashboard' },
  { to: '/empresas', label: 'Empresas', icon: 'business' },
  { to: '/productos', label: 'Productos', icon: 'inventory_2' },
  { to: '/inventario', label: 'Inventario', icon: 'warehouse' },
  { to: '/categorias', label: 'Categorías', icon: 'category' },
  { to: '/clientes', label: 'Clientes', icon: 'people' },
  { to: '/ordenes', label: 'Órdenes', icon: 'shopping_cart' },
  { to: '/usuarios', label: 'Usuarios', icon: 'admin_panel_settings' },
];

function toggleLeftDrawer() {
  leftDrawerOpen.value = !leftDrawerOpen.value;
}

function logout() {
  authStore.logout();
  $q.notify({ type: 'positive', message: 'Sesión cerrada correctamente' });
  router.push('/login');
}
</script>

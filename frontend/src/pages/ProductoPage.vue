<template>
  <q-page padding>
    <div class="row items-center justify-between q-mb-md">
      <div class="text-h4 text-primary">Productos</div>
      <q-btn v-if="authStore.isAdmin" color="primary" icon="add" label="Nuevo Producto" @click="openDialog()" />
    </div>
    <q-table :rows="productos" :columns="columns" row-key="codigo" :loading="loading" :filter="filter" bordered flat dense>
      <template v-slot:top-right>
        <q-input borderless dense debounce="300" v-model="filter" placeholder="Buscar">
          <template v-slot:append><q-icon name="search" /></template>
        </q-input>
      </template>
      <template v-slot:body-cell-acciones="{ row }">
        <q-td class="text-center">
          <q-btn v-if="authStore.isAdmin" flat round icon="edit" color="primary" @click="openDialog(row)" />
          <q-btn v-if="authStore.isAdmin" flat round icon="delete" color="negative" @click="confirmDelete(row)" />
        </q-td>
      </template>
    </q-table>

    <q-dialog v-model="dialog" persistent>
      <q-card style="min-width: 450px">
        <q-card-section class="bg-primary text-white">
          <div class="text-h6">{{ isEdit ? 'Editar Producto' : 'Nuevo Producto' }}</div>
        </q-card-section>
        <q-card-section>
          <q-form @submit="save" class="q-gutter-md">
            <q-input v-model="form.codigo" label="Código" outlined dense :disable="isEdit" :rules="[v=>!!v||'Obligatorio']" />
            <q-input v-model="form.nombre" label="Nombre" outlined dense :rules="[v=>!!v||'Obligatorio']" />
            <q-input v-model="form.caracteristicas" label="Características" outlined dense type="textarea" />
            <q-input v-model="form.precioCop" label="Precio COP" outlined dense type="number" :rules="[v=>v>=0||'No negativo']" />
            <q-input v-model="form.precioUsd" label="Precio USD" outlined dense type="number" :rules="[v=>v>=0||'No negativo']" />
            <q-input v-model="form.precioEur" label="Precio EUR" outlined dense type="number" :rules="[v=>v>=0||'No negativo']" />
            <q-select v-model="form.nitEmpresa" :options="empresaOptions" label="Empresa" outlined dense :rules="[v=>!!v||'Obligatorio']" emit-value map-options />
            <div class="row justify-end q-gutter-sm">
              <q-btn flat label="Cancelar" color="grey" v-close-popup />
              <q-btn type="submit" label="Guardar" color="primary" :loading="saving" />
            </div>
          </q-form>
        </q-card-section>
      </q-card>
    </q-dialog>
  </q-page>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue';
import { useQuasar } from 'quasar';
import { useAuthStore } from 'stores/auth';
import { productoService } from 'services/productoService';
import { empresaService } from 'services/empresaService';

const $q = useQuasar();
const authStore = useAuthStore();
const productos = ref([]);
const empresaOptions = ref([]);
const loading = ref(false);
const filter = ref('');
const dialog = ref(false);
const saving = ref(false);
const isEdit = ref(false);
const form = reactive({ codigo: '', nombre: '', caracteristicas: '', precioCop: 0, precioUsd: 0, precioEur: 0, nitEmpresa: '' });

const columns = [
  { name: 'codigo', label: 'Código', field: 'codigo', align: 'left', sortable: true },
  { name: 'nombre', label: 'Nombre', field: 'nombre', align: 'left', sortable: true },
  { name: 'precioCop', label: 'COP', field: 'precioCop', align: 'right', sortable: true },
  { name: 'precioUsd', label: 'USD', field: 'precioUsd', align: 'right', sortable: true },
  { name: 'precioEur', label: 'EUR', field: 'precioEur', align: 'right', sortable: true },
  { name: 'nombreEmpresa', label: 'Empresa', field: 'nombreEmpresa', align: 'left' },
  { name: 'acciones', label: 'Acciones', field: 'acciones', align: 'center' },
];

function openDialog(row) {
  isEdit.value = !!row;
  if (row) Object.assign(form, row);
  else Object.assign(form, { codigo: '', nombre: '', caracteristicas: '', precioCop: 0, precioUsd: 0, precioEur: 0, nitEmpresa: '' });
  dialog.value = true;
}

async function save() {
  saving.value = true;
  try {
    if (isEdit.value) {
      await productoService.update(form.codigo, form);
      $q.notify({ type: 'positive', message: 'Producto actualizado' });
    } else {
      await productoService.create(form);
      $q.notify({ type: 'positive', message: 'Producto creado' });
    }
    dialog.value = false;
    await load();
  } catch (err) {
    $q.notify({ type: 'negative', message: err.response?.data?.message || 'Error' });
  } finally {
    saving.value = false;
  }
}

function confirmDelete(row) {
  $q.dialog({ title: 'Confirmar', message: `¿Eliminar producto ${row.nombre}?`, cancel: true, persistent: true })
    .onOk(async () => {
      try {
        await productoService.delete(row.codigo);
        $q.notify({ type: 'positive', message: 'Producto eliminado' });
        await load();
      } catch (err) {
        $q.notify({ type: 'negative', message: err.response?.data?.message || 'Error' });
      }
    });
}

async function load() {
  loading.value = true;
  try {
    const [prodRes, empRes] = await Promise.all([productoService.getAll(), empresaService.getAll()]);
    productos.value = prodRes.data;
    empresaOptions.value = empRes.data.map(e => ({ label: e.nombre, value: e.nit }));
  } catch (err) {
    $q.notify({ type: 'negative', message: 'Error cargando productos' });
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

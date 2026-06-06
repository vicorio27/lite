<template>
  <q-page padding>
    <div class="row items-center justify-between q-mb-md">
      <div class="text-h4 text-primary">Clientes</div>
      <q-btn v-if="authStore.isAdmin" color="primary" icon="add" label="Nuevo Cliente" @click="openDialog()" />
    </div>
    <q-table :rows="clientes" :columns="columns" row-key="id" :loading="loading" :filter="filter" bordered flat dense>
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
      <q-card style="min-width: 350px">
        <q-card-section class="bg-primary text-white"><div class="text-h6">{{ isEdit ? 'Editar' : 'Nuevo' }} Cliente</div></q-card-section>
        <q-card-section>
          <q-form @submit="save" class="q-gutter-md">
            <q-input v-model="form.nombre" label="Nombre" outlined dense :rules="[v=>!!v||'Obligatorio']" />
            <q-input v-model="form.email" label="Email" outlined dense type="email" />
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
import { clienteService } from 'services/clienteService';

const $q = useQuasar();
const authStore = useAuthStore();
const clientes = ref([]);
const loading = ref(false);
const filter = ref('');
const dialog = ref(false);
const saving = ref(false);
const isEdit = ref(false);
const form = reactive({ id: null, nombre: '', email: '' });

const columns = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', sortable: true },
  { name: 'nombre', label: 'Nombre', field: 'nombre', align: 'left', sortable: true },
  { name: 'email', label: 'Email', field: 'email', align: 'left' },
  { name: 'acciones', label: 'Acciones', field: 'acciones', align: 'center' },
];

function openDialog(row) {
  isEdit.value = !!row;
  if (row) Object.assign(form, row);
  else Object.assign(form, { id: null, nombre: '', email: '' });
  dialog.value = true;
}

async function save() {
  saving.value = true;
  try {
    if (isEdit.value) {
      await clienteService.update(form.id, form);
      $q.notify({ type: 'positive', message: 'Cliente actualizado' });
    } else {
      await clienteService.create(form);
      $q.notify({ type: 'positive', message: 'Cliente creado' });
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
  $q.dialog({ title: 'Confirmar', message: `¿Eliminar cliente ${row.nombre}?`, cancel: true, persistent: true })
    .onOk(async () => {
      try {
        await clienteService.delete(row.id);
        $q.notify({ type: 'positive', message: 'Cliente eliminado' });
        await load();
      } catch (err) {
        $q.notify({ type: 'negative', message: err.response?.data?.message || 'Error' });
      }
    });
}

async function load() {
  loading.value = true;
  try {
    const { data } = await clienteService.getAll();
    clientes.value = data;
  } catch (err) {
    $q.notify({ type: 'negative', message: 'Error cargando clientes' });
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

<template>
  <q-page padding>
    <div class="row items-center justify-between q-mb-md">
      <div class="text-h4 text-primary">Empresas</div>
      <q-btn v-if="authStore.isAdmin" color="primary" icon="add" label="Nueva Empresa" @click="openDialog()" />
    </div>
    <q-table
      :rows="empresas"
      :columns="columns"
      row-key="nit"
      :loading="loading"
      :filter="filter"
      bordered
      flat
      dense
    >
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
      <q-card style="min-width: 400px">
        <q-card-section class="bg-primary text-white">
          <div class="text-h6">{{ isEdit ? 'Editar Empresa' : 'Nueva Empresa' }}</div>
        </q-card-section>
        <q-card-section>
          <q-form @submit="save" class="q-gutter-md">
            <q-input v-model="form.nit" label="NIT" outlined dense :disable="isEdit" :rules="[v=>!!v||'Obligatorio']" />
            <q-input v-model="form.nombre" label="Nombre" outlined dense :rules="[v=>!!v||'Obligatorio']" />
            <q-input v-model="form.direccion" label="Dirección" outlined dense />
            <q-input v-model="form.telefono" label="Teléfono" outlined dense />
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
import { empresaService } from 'services/empresaService';

const $q = useQuasar();
const authStore = useAuthStore();
const empresas = ref([]);
const loading = ref(false);
const filter = ref('');
const dialog = ref(false);
const saving = ref(false);
const isEdit = ref(false);
const form = reactive({ nit: '', nombre: '', direccion: '', telefono: '' });

const columns = [
  { name: 'nit', label: 'NIT', field: 'nit', align: 'left', sortable: true },
  { name: 'nombre', label: 'Nombre', field: 'nombre', align: 'left', sortable: true },
  { name: 'direccion', label: 'Dirección', field: 'direccion', align: 'left' },
  { name: 'telefono', label: 'Teléfono', field: 'telefono', align: 'left' },
  { name: 'acciones', label: 'Acciones', field: 'acciones', align: 'center' },
];

function openDialog(row) {
  isEdit.value = !!row;
  if (row) {
    Object.assign(form, row);
  } else {
    Object.assign(form, { nit: '', nombre: '', direccion: '', telefono: '' });
  }
  dialog.value = true;
}

async function save() {
  saving.value = true;
  try {
    if (isEdit.value) {
      await empresaService.update(form.nit, form);
      $q.notify({ type: 'positive', message: 'Empresa actualizada' });
    } else {
      await empresaService.create(form);
      $q.notify({ type: 'positive', message: 'Empresa creada' });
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
  $q.dialog({
    title: 'Confirmar',
    message: `¿Eliminar empresa ${row.nombre}?`,
    cancel: true,
    persistent: true,
  }).onOk(async () => {
    try {
      await empresaService.delete(row.nit);
      $q.notify({ type: 'positive', message: 'Empresa eliminada' });
      await load();
    } catch (err) {
      $q.notify({ type: 'negative', message: err.response?.data?.message || 'Error' });
    }
  });
}

async function load() {
  loading.value = true;
  try {
    const { data } = await empresaService.getAll();
    empresas.value = data;
  } catch (err) {
    $q.notify({ type: 'negative', message: 'Error cargando empresas' });
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

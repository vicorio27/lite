<template>
  <q-page padding>
    <div class="row items-center justify-between q-mb-md">
      <div class="text-h4 text-primary">Usuarios</div>
      <q-btn color="primary" icon="add" label="Nuevo Usuario" @click="openDialog()" />
    </div>
    <q-table :rows="usuarios" :columns="columns" row-key="id" :loading="loading" :filter="filter" bordered flat dense>
      <template v-slot:top-right>
        <q-input borderless dense debounce="300" v-model="filter" placeholder="Buscar">
          <template v-slot:append><q-icon name="search" /></template>
        </q-input>
      </template>
      <template v-slot:body-cell-acciones="{ row }">
        <q-td class="text-center">
          <q-btn flat round icon="delete" color="negative" @click="confirmDelete(row)" />
        </q-td>
      </template>
    </q-table>

    <q-dialog v-model="dialog" persistent>
      <q-card style="min-width: 350px">
        <q-card-section class="bg-primary text-white"><div class="text-h6">Nuevo Usuario</div></q-card-section>
        <q-card-section>
          <q-form @submit="save" class="q-gutter-md">
            <q-input v-model="form.correo" label="Correo" outlined dense type="email" :rules="[v=>!!v||'Obligatorio']" />
            <q-input v-model="form.password" label="Contraseña" outlined dense type="password" :rules="[v=>!!v||'Obligatorio']" />
            <q-select v-model="form.rolId" :options="[{label:'ADMIN', value:1},{label:'EXTERNO', value:2}]" label="Rol" outlined dense emit-value map-options :rules="[v=>!!v||'Obligatorio']" />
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
import { usuarioService } from 'services/usuarioService';

const $q = useQuasar();
const usuarios = ref([]);
const loading = ref(false);
const filter = ref('');
const dialog = ref(false);
const saving = ref(false);
const form = reactive({ correo: '', password: '', rolId: null });

const columns = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', sortable: true },
  { name: 'correo', label: 'Correo', field: 'correo', align: 'left', sortable: true },
  { name: 'rol', label: 'Rol', field: 'rol', align: 'left', sortable: true },
  { name: 'acciones', label: 'Acciones', field: 'acciones', align: 'center' },
];

function openDialog() {
  Object.assign(form, { correo: '', password: '', rolId: null });
  dialog.value = true;
}

async function save() {
  saving.value = true;
  try {
    await usuarioService.create(form);
    $q.notify({ type: 'positive', message: 'Usuario creado' });
    dialog.value = false;
    await load();
  } catch (err) {
    $q.notify({ type: 'negative', message: err.response?.data?.message || 'Error' });
  } finally {
    saving.value = false;
  }
}

function confirmDelete(row) {
  $q.dialog({ title: 'Confirmar', message: `¿Eliminar usuario ${row.correo}?`, cancel: true, persistent: true })
    .onOk(async () => {
      try {
        await usuarioService.delete(row.id);
        $q.notify({ type: 'positive', message: 'Usuario eliminado' });
        await load();
      } catch (err) {
        $q.notify({ type: 'negative', message: err.response?.data?.message || 'Error' });
      }
    });
}

async function load() {
  loading.value = true;
  try {
    const { data } = await usuarioService.getAll();
    usuarios.value = data;
  } catch (err) {
    $q.notify({ type: 'negative', message: 'Error cargando usuarios' });
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

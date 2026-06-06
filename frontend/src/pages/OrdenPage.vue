<template>
  <q-page padding>
    <div class="row items-center justify-between q-mb-md">
      <div class="text-h4 text-primary">Órdenes</div>
      <q-btn v-if="authStore.isAdmin" color="primary" icon="add" label="Nueva Orden" @click="openDialog()" />
    </div>
    <q-table :rows="ordenes" :columns="columns" row-key="id" :loading="loading" :filter="filter" bordered flat dense>
      <template v-slot:top-right>
        <q-input borderless dense debounce="300" v-model="filter" placeholder="Buscar">
          <template v-slot:append><q-icon name="search" /></template>
        </q-input>
      </template>
      <template v-slot:body-cell-detalles="{ row }">
        <q-td>
          <q-list dense>
            <q-item v-for="d in row.detalles" :key="d.productoCodigo">
              <q-item-section>{{ d.nombreProducto }} x{{ d.cantidad }}</q-item-section>
              <q-item-section side>${{ d.subtotal }}</q-item-section>
            </q-item>
          </q-list>
        </q-td>
      </template>
    </q-table>

    <q-dialog v-model="dialog" persistent>
      <q-card style="min-width: 500px">
        <q-card-section class="bg-primary text-white"><div class="text-h6">Nueva Orden</div></q-card-section>
        <q-card-section>
          <q-form @submit="save" class="q-gutter-md">
            <q-select v-model="form.clienteId" :options="clienteOptions" label="Cliente" outlined dense emit-value map-options :rules="[v=>!!v||'Obligatorio']" />
            <div v-for="(det, idx) in form.detalles" :key="idx" class="row q-col-gutter-sm items-center">
              <div class="col-5">
                <q-select v-model="det.productoCodigo" :options="productoOptions" label="Producto" outlined dense emit-value map-options />
              </div>
              <div class="col-3">
                <q-input v-model="det.cantidad" label="Cantidad" outlined dense type="number" />
              </div>
              <div class="col-3">
                <q-input v-model="det.precioUnitario" label="Precio Unitario" outlined dense type="number" />
              </div>
              <div class="col-1">
                <q-btn flat round icon="remove" color="negative" @click="form.detalles.splice(idx, 1)" />
              </div>
            </div>
            <q-btn flat icon="add" label="Agregar producto" color="primary" @click="form.detalles.push({ productoCodigo: '', cantidad: 1, precioUnitario: 0 })" />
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
import { ordenService } from 'services/ordenService';
import { clienteService } from 'services/clienteService';
import { productoService } from 'services/productoService';

const $q = useQuasar();
const authStore = useAuthStore();
const ordenes = ref([]);
const clienteOptions = ref([]);
const productoOptions = ref([]);
const loading = ref(false);
const filter = ref('');
const dialog = ref(false);
const saving = ref(false);
const form = reactive({ clienteId: null, detalles: [{ productoCodigo: '', cantidad: 1, precioUnitario: 0 }] });

const columns = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', sortable: true },
  { name: 'nombreCliente', label: 'Cliente', field: 'nombreCliente', align: 'left', sortable: true },
  { name: 'fecha', label: 'Fecha', field: 'fecha', align: 'left', sortable: true },
  { name: 'total', label: 'Total', field: 'total', align: 'right', sortable: true },
  { name: 'detalles', label: 'Detalles', field: 'detalles', align: 'left' },
];

function openDialog() {
  Object.assign(form, { clienteId: null, detalles: [{ productoCodigo: '', cantidad: 1, precioUnitario: 0 }] });
  dialog.value = true;
}

async function save() {
  saving.value = true;
  try {
    await ordenService.create(form);
    $q.notify({ type: 'positive', message: 'Orden creada' });
    dialog.value = false;
    await load();
  } catch (err) {
    $q.notify({ type: 'negative', message: err.response?.data?.message || 'Error' });
  } finally {
    saving.value = false;
  }
}

async function load() {
  loading.value = true;
  try {
    const [ordRes, cliRes, prodRes] = await Promise.all([
      ordenService.getAll(),
      clienteService.getAll(),
      productoService.getAll(),
    ]);
    ordenes.value = ordRes.data;
    clienteOptions.value = cliRes.data.map(c => ({ label: c.nombre, value: c.id }));
    productoOptions.value = prodRes.data.map(p => ({ label: p.nombre, value: p.codigo }));
  } catch (err) {
    $q.notify({ type: 'negative', message: 'Error cargando órdenes' });
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

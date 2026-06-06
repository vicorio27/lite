<template>
  <q-page padding>
    <div class="row items-center justify-between q-mb-md">
      <div class="text-h4 text-primary">Inventario</div>
      <div class="row q-gutter-sm">
        <q-btn v-if="authStore.isAdmin" color="primary" icon="add" label="Nuevo" @click="openDialog()" />
        <q-btn color="teal" icon="picture_as_pdf" label="Descargar PDF" @click="downloadPdf" />
        <q-btn v-if="authStore.isAdmin" color="orange" icon="email" label="Enviar PDF" @click="openEmailDialog" />
      </div>
    </div>
    <q-table :rows="inventario" :columns="columns" row-key="id" :loading="loading" :filter="filter" bordered flat dense>
      <template v-slot:top-right>
        <q-input borderless dense debounce="300" v-model="filter" placeholder="Buscar">
          <template v-slot:append><q-icon name="search" /></template>
        </q-input>
      </template>
    </q-table>

    <q-dialog v-model="dialog" persistent>
      <q-card style="min-width: 400px">
        <q-card-section class="bg-primary text-white"><div class="text-h6">Nuevo Inventario</div></q-card-section>
        <q-card-section>
          <q-form @submit="save" class="q-gutter-md">
            <q-select v-model="form.nitEmpresa" :options="empresaOptions" label="Empresa" outlined dense emit-value map-options :rules="[v=>!!v||'Obligatorio']" />
            <q-select v-model="form.productoCodigo" :options="productoOptions" label="Producto" outlined dense emit-value map-options :rules="[v=>!!v||'Obligatorio']" />
            <q-input v-model="form.stock" label="Stock" outlined dense type="number" :rules="[v=>v>=0||'No negativo']" />
            <div class="row justify-end q-gutter-sm">
              <q-btn flat label="Cancelar" color="grey" v-close-popup />
              <q-btn type="submit" label="Guardar" color="primary" :loading="saving" />
            </div>
          </q-form>
        </q-card-section>
      </q-card>
    </q-dialog>

    <q-dialog v-model="emailDialog" persistent>
      <q-card style="min-width: 400px">
        <q-card-section class="bg-orange text-white"><div class="text-h6">Enviar PDF por correo</div></q-card-section>
        <q-card-section>
          <q-form @submit="sendEmail" class="q-gutter-md">
            <q-input v-model="emailForm.destinatario" label="Destinatario" outlined dense type="email" :rules="[v=>!!v||'Obligatorio']" />
            <q-input v-model="emailForm.asunto" label="Asunto" outlined dense />
            <q-input v-model="emailForm.mensaje" label="Mensaje" outlined dense type="textarea" />
            <div class="row justify-end q-gutter-sm">
              <q-btn flat label="Cancelar" color="grey" v-close-popup />
              <q-btn type="submit" label="Enviar" color="orange" :loading="sendingEmail" />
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
import { inventarioService } from 'services/inventarioService';
import { empresaService } from 'services/empresaService';
import { productoService } from 'services/productoService';

const $q = useQuasar();
const authStore = useAuthStore();
const inventario = ref([]);
const empresaOptions = ref([]);
const productoOptions = ref([]);
const loading = ref(false);
const filter = ref('');
const dialog = ref(false);
const saving = ref(false);
const emailDialog = ref(false);
const sendingEmail = ref(false);
const form = reactive({ nitEmpresa: '', productoCodigo: '', stock: 0 });
const emailForm = reactive({ destinatario: '', asunto: '', mensaje: '' });

const columns = [
  { name: 'id', label: 'ID', field: 'id', align: 'left', sortable: true },
  { name: 'nombreEmpresa', label: 'Empresa', field: 'nombreEmpresa', align: 'left', sortable: true },
  { name: 'nombreProducto', label: 'Producto', field: 'nombreProducto', align: 'left', sortable: true },
  { name: 'productoCodigo', label: 'Código', field: 'productoCodigo', align: 'left' },
  { name: 'stock', label: 'Stock', field: 'stock', align: 'right', sortable: true },
];

function openDialog() {
  Object.assign(form, { nitEmpresa: '', productoCodigo: '', stock: 0 });
  dialog.value = true;
}

function openEmailDialog() {
  Object.assign(emailForm, { destinatario: '', asunto: 'Reporte de Inventario', mensaje: 'Adjunto encontrará el reporte de inventario.' });
  emailDialog.value = true;
}

async function save() {
  saving.value = true;
  try {
    await inventarioService.create(form);
    $q.notify({ type: 'positive', message: 'Inventario creado' });
    dialog.value = false;
    await load();
  } catch (err) {
    $q.notify({ type: 'negative', message: err.response?.data?.message || 'Error' });
  } finally {
    saving.value = false;
  }
}

async function downloadPdf() {
  try {
    const { data } = await inventarioService.downloadPdf();
    const blob = new Blob([data], { type: 'application/pdf' });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'inventario.pdf';
    a.click();
    window.URL.revokeObjectURL(url);
    $q.notify({ type: 'positive', message: 'PDF descargado' });
  } catch (err) {
    $q.notify({ type: 'negative', message: 'Error descargando PDF' });
  }
}

async function sendEmail() {
  sendingEmail.value = true;
  try {
    await inventarioService.sendEmail(emailForm);
    $q.notify({ type: 'positive', message: 'Correo enviado' });
    emailDialog.value = false;
  } catch (err) {
    $q.notify({ type: 'negative', message: err.response?.data?.message || 'Error enviando correo' });
  } finally {
    sendingEmail.value = false;
  }
}

async function load() {
  loading.value = true;
  try {
    const [invRes, empRes, prodRes] = await Promise.all([
      inventarioService.getAll(),
      empresaService.getAll(),
      productoService.getAll(),
    ]);
    inventario.value = invRes.data;
    empresaOptions.value = empRes.data.map(e => ({ label: e.nombre, value: e.nit }));
    productoOptions.value = prodRes.data.map(p => ({ label: p.nombre, value: p.codigo }));
  } catch (err) {
    $q.notify({ type: 'negative', message: 'Error cargando inventario' });
  } finally {
    loading.value = false;
  }
}

onMounted(load);
</script>

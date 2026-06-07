<template>
  <q-page padding>
    <div class="text-h4 text-primary q-mb-md">Dashboard</div>
    <div class="row q-col-gutter-md">
      <div class="col-xs-12 col-sm-6 col-md-3" v-for="kpi in kpis" :key="kpi.label">
        <q-card class="kpi-card" :class="kpi.color">
          <q-card-section class="text-white">
            <div class="text-h6">{{ kpi.label }}</div>
            <div class="text-h4 text-bold">{{ kpi.value }}</div>
          </q-card-section>
        </q-card>
      </div>
    </div>
    <div class="row q-col-gutter-md q-mt-md">
      <div class="col-xs-12 col-md-6">
        <q-card>
          <q-card-section>
            <div class="text-h6 text-primary">Empresas</div>
          </q-card-section>
          <q-card-section>
            <q-list dense>
              <q-item v-for="emp in empresas.slice(0,5)" :key="emp.nit">
                <q-item-section>{{ emp.nombre }}</q-item-section>
                <q-item-section side>{{ emp.nit }}</q-item-section>
              </q-item>
            </q-list>
          </q-card-section>
        </q-card>
      </div>
      <div class="col-xs-12 col-md-6">
        <q-card>
          <q-card-section>
            <div class="text-h6 text-primary">Productos</div>
          </q-card-section>
          <q-card-section>
            <q-list dense>
              <q-item v-for="prod in productos.slice(0,5)" :key="prod.codigo">
                <q-item-section>{{ prod.nombre }}</q-item-section>
                <q-item-section side>{{ prod.codigo }}</q-item-section>
              </q-item>
            </q-list>
          </q-card-section>
        </q-card>
      </div>
    </div>
  </q-page>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRoute } from 'vue-router';
import { useQuasar } from 'quasar';
import { empresaService } from 'services/empresaService';
import { productoService } from 'services/productoService';
import { inventarioService } from 'services/inventarioService';

const $q = useQuasar();
const route = useRoute();
const kpis = ref([
  { label: 'Empresas', value: 0, color: 'bg-blue-9' },
  { label: 'Productos', value: 0, color: 'bg-teal-9' },
  { label: 'Inventario', value: 0, color: 'bg-deep-orange-9' },
  { label: 'Categorías', value: 0, color: 'bg-purple-9' },
]);
const empresas = ref([]);
const productos = ref([]);

const preloaded = route.meta.preloaded;
if (preloaded) {
  empresas.value = preloaded.empresas;
  productos.value = preloaded.productos;
  kpis.value[0].value = preloaded.empresas.length;
  kpis.value[1].value = preloaded.productos.length;
  kpis.value[2].value = preloaded.inventario.length;
}

onMounted(async () => {
  if (preloaded) return;
  try {
    const [empRes, prodRes, invRes] = await Promise.all([
      empresaService.getAll(),
      productoService.getAll(),
      inventarioService.getAll(),
    ]);
    empresas.value = empRes.data;
    productos.value = prodRes.data;
    kpis.value[0].value = empRes.data.length;
    kpis.value[1].value = prodRes.data.length;
    kpis.value[2].value = invRes.data.length;
  } catch (err) {
    $q.notify({ type: 'negative', message: 'Error cargando dashboard' });
  }
});
</script>

<style scoped>
.kpi-card {
  border-radius: 8px;
}
</style>

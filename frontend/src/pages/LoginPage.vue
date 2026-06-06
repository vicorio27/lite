<template>
  <q-layout>
    <q-page-container>
      <q-page class="flex flex-center bg-grey-2">
        <q-card class="login-card" style="min-width: 360px; max-width: 90vw">
          <q-card-section class="bg-primary text-white text-center">
            <q-avatar size="64px" icon="business" color="white" text-color="primary" class="q-mb-sm" />
            <div class="text-h5 text-bold">Lite Thinking</div>
            <div class="text-caption">Inventario Empresarial</div>
          </q-card-section>
          <q-card-section>
            <q-form @submit="onSubmit" class="q-gutter-md">
              <q-input
                v-model="form.correo"
                label="Correo electrónico"
                type="email"
                :rules="[v => !!v || 'El correo es obligatorio', v => /.+@.+/.test(v) || 'Correo inválido']"
                outlined
                dense
                prefix-icon="email"
              />
              <q-input
                v-model="form.password"
                label="Contraseña"
                :type="isPwd ? 'password' : 'text'"
                :rules="[v => !!v || 'La contraseña es obligatoria']"
                outlined
                dense
              >
                <template v-slot:append>
                  <q-icon :name="isPwd ? 'visibility_off' : 'visibility'" class="cursor-pointer" @click="isPwd = !isPwd" />
                </template>
              </q-input>
              <q-btn type="submit" color="primary" class="full-width" :loading="loading" label="Iniciar sesión" />
            </q-form>
          </q-card-section>
          <q-card-section class="text-center text-grey">
            <div class="text-caption">Credenciales de prueba:</div>
            <div class="text-caption">Admin: admin@litethinking.com / Admin123*</div>
            <div class="text-caption">Externo: externo@litethinking.com / Visit123*</div>
          </q-card-section>
        </q-card>
      </q-page>
    </q-page-container>
  </q-layout>
</template>

<script setup>
import { ref, reactive } from 'vue';
import { useRouter } from 'vue-router';
import { useAuthStore } from 'stores/auth';
import { useQuasar } from 'quasar';
import { authService } from 'services/authService';

const $q = useQuasar();
const router = useRouter();
const authStore = useAuthStore();
const loading = ref(false);
const isPwd = ref(true);
const form = reactive({ correo: '', password: '' });

async function onSubmit() {
  loading.value = true;
  try {
    const { data } = await authService.login(form);
    authStore.setAuth(data);
    $q.notify({ type: 'positive', message: 'Bienvenido' });
    router.push('/');
  } catch (err) {
    $q.notify({ type: 'negative', message: err.response?.data?.message || 'Credenciales inválidas' });
  } finally {
    loading.value = false;
  }
}
</script>

<style scoped>
.login-card {
  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0,0,0,0.15);
}
</style>

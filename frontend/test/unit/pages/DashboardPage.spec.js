import { describe, it, expect, vi, beforeEach } from 'vitest';
import { mount } from '@vue/test-utils';
import { createPinia, setActivePinia } from 'pinia';
import { Quasar, QLayout, QPageContainer, QPage } from 'quasar';
import DashboardPage from 'pages/DashboardPage.vue';
import { empresaService } from 'services/empresaService';
import { productoService } from 'services/productoService';
import { inventarioService } from 'services/inventarioService';

vi.mock('services/empresaService', () => ({
  empresaService: {
    getAll: vi.fn().mockResolvedValue({ data: [] }),
  },
}));

vi.mock('services/productoService', () => ({
  productoService: {
    getAll: vi.fn().mockResolvedValue({ data: [] }),
  },
}));

vi.mock('services/inventarioService', () => ({
  inventarioService: {
    getAll: vi.fn().mockResolvedValue({ data: [] }),
  },
}));

vi.mock('vue-router', () => ({
  useRoute: () => ({
    meta: {},
  }),
}));

const mountWithLayout = (component) => {
  return mount({
    template: '<q-layout><q-page-container><q-page><dashboard-page /></q-page></q-page-container></q-layout>',
    components: { QLayout, QPageContainer, QPage, DashboardPage: component },
  }, {
    global: {
      plugins: [Quasar],
    },
  });
};

describe('DashboardPage', () => {
  beforeEach(() => {
    setActivePinia(createPinia());
    vi.clearAllMocks();
  });

  it('should render dashboard title and KPI labels', () => {
    const wrapper = mountWithLayout(DashboardPage);

    expect(wrapper.text()).toContain('Dashboard');
    expect(wrapper.text()).toContain('Empresas');
    expect(wrapper.text()).toContain('Productos');
    expect(wrapper.text()).toContain('Inventario');
    expect(wrapper.text()).toContain('Categorías');
  });

  it('should initialize KPI values to 0', () => {
    const wrapper = mountWithLayout(DashboardPage);

    const vm = wrapper.findComponent(DashboardPage).vm;
    expect(vm.kpis[0].value).toBe(0);
    expect(vm.kpis[1].value).toBe(0);
    expect(vm.kpis[2].value).toBe(0);
    expect(vm.kpis[3].value).toBe(0);
  });

  it('should have empty empresas and productos arrays initially', () => {
    const wrapper = mountWithLayout(DashboardPage);

    const vm = wrapper.findComponent(DashboardPage).vm;
    expect(vm.empresas).toEqual([]);
    expect(vm.productos).toEqual([]);
  });

  it('should render empresas and productos sections', () => {
    const wrapper = mountWithLayout(DashboardPage);

    expect(wrapper.text()).toContain('Empresas');
    expect(wrapper.text()).toContain('Productos');
  });
});

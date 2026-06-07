import { config } from '@vue/test-utils';
import { Quasar } from 'quasar';
import { createPinia, setActivePinia } from 'pinia';
import { vi } from 'vitest';

// Mock Quasar plugins globally
config.global.plugins = [Quasar];

// Global mock for useQuasar
vi.mock('quasar', async () => {
  const actual = await vi.importActual('quasar');
  return {
    ...actual,
    useQuasar: () => ({
      notify: vi.fn(),
      dialog: vi.fn(),
      loading: vi.fn(),
    }),
  };
});

// Reset Pinia and localStorage before each test
beforeEach(() => {
  setActivePinia(createPinia());
  localStorage.clear();
});

afterEach(() => {
  vi.restoreAllMocks();
});

import { describe, it, expect, beforeEach } from 'vitest';
import { createPinia, setActivePinia } from 'pinia';
import { useAuthStore } from 'stores/auth';

describe('Auth Store', () => {
  beforeEach(() => {
    setActivePinia(createPinia());
    localStorage.clear();
  });

  it('should initialize with null token and user', () => {
    const store = useAuthStore();
    expect(store.token).toBeNull();
    expect(store.user).toBeNull();
    expect(store.isAuthenticated).toBe(false);
    expect(store.isAdmin).toBe(false);
  });

  it('should set auth data and persist to localStorage', () => {
    const store = useAuthStore();
    const authData = {
      token: 'abc123',
      correo: 'admin@litethinking.com',
      rol: 'ADMIN',
    };

    store.setAuth(authData);

    expect(store.token).toBe('abc123');
    expect(store.user).toEqual({ correo: 'admin@litethinking.com', rol: 'ADMIN' });
    expect(store.isAuthenticated).toBe(true);
    expect(store.isAdmin).toBe(true);
    expect(localStorage.getItem('token')).toBe('abc123');
    expect(localStorage.getItem('user')).toBe(JSON.stringify({ correo: 'admin@litethinking.com', rol: 'ADMIN' }));
  });

  it('should handle non-admin user', () => {
    const store = useAuthStore();
    store.setAuth({ token: 'xyz', correo: 'externo@litethinking.com', rol: 'EXTERNO' });

    expect(store.isAdmin).toBe(false);
    expect(store.isAuthenticated).toBe(true);
  });

  it('should clear auth on logout', () => {
    const store = useAuthStore();
    store.setAuth({ token: 'abc', correo: 'test@test.com', rol: 'ADMIN' });

    store.logout();

    expect(store.token).toBeNull();
    expect(store.user).toBeNull();
    expect(store.isAuthenticated).toBe(false);
    expect(store.isAdmin).toBe(false);
    expect(localStorage.getItem('token')).toBeNull();
    expect(localStorage.getItem('user')).toBeNull();
  });

  it('should restore state from localStorage on init', () => {
    localStorage.setItem('token', 'restored-token');
    localStorage.setItem('user', JSON.stringify({ correo: 'restored@test.com', rol: 'ADMIN' }));

    setActivePinia(createPinia());
    const store = useAuthStore();

    expect(store.token).toBe('restored-token');
    expect(store.user?.correo).toBe('restored@test.com');
    expect(store.isAdmin).toBe(true);
  });
});

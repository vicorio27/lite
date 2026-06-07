import { describe, it, expect, vi } from 'vitest';
import { empresaService } from 'services/empresaService';
import { api } from 'boot/axios';

vi.mock('boot/axios', () => ({
  api: {
    get: vi.fn(),
    post: vi.fn(),
    put: vi.fn(),
    delete: vi.fn(),
  },
}));

describe('Empresa Service', () => {
  it('getAll should call api.get with /empresas', async () => {
    const mockResponse = { data: [{ nit: '123', nombre: 'Test' }] };
    api.get.mockResolvedValue(mockResponse);

    const result = await empresaService.getAll();

    expect(api.get).toHaveBeenCalledWith('/empresas');
    expect(result).toEqual(mockResponse);
  });

  it('getById should call api.get with /empresas/:nit', async () => {
    const mockResponse = { data: { nit: '123', nombre: 'Test' } };
    api.get.mockResolvedValue(mockResponse);

    const result = await empresaService.getById('123');

    expect(api.get).toHaveBeenCalledWith('/empresas/123');
    expect(result).toEqual(mockResponse);
  });

  it('create should call api.post with data', async () => {
    const newEmpresa = { nit: '456', nombre: 'New', direccion: 'Street 1', telefono: '123' };
    const mockResponse = { data: newEmpresa };
    api.post.mockResolvedValue(mockResponse);

    const result = await empresaService.create(newEmpresa);

    expect(api.post).toHaveBeenCalledWith('/empresas', newEmpresa);
    expect(result).toEqual(mockResponse);
  });

  it('update should call api.put with nit and data', async () => {
    const updatedData = { nombre: 'Updated' };
    const mockResponse = { data: { nit: '123', nombre: 'Updated' } };
    api.put.mockResolvedValue(mockResponse);

    const result = await empresaService.update('123', updatedData);

    expect(api.put).toHaveBeenCalledWith('/empresas/123', updatedData);
    expect(result).toEqual(mockResponse);
  });

  it('delete should call api.delete with /empresas/:nit', async () => {
    api.delete.mockResolvedValue({ data: null });

    await empresaService.delete('123');

    expect(api.delete).toHaveBeenCalledWith('/empresas/123');
  });
});

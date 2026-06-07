import { describe, it, expect, vi } from 'vitest';
import { authService } from 'services/authService';
import { api } from 'boot/axios';

vi.mock('boot/axios', () => ({
  api: {
    post: vi.fn(),
  },
}));

describe('Auth Service', () => {
  it('should call api.post with correct credentials', async () => {
    const credentials = { correo: 'test@test.com', password: 'password123' };
    const mockResponse = { data: { token: 'abc123', correo: 'test@test.com', rol: 'ADMIN' } };
    api.post.mockResolvedValue(mockResponse);

    const result = await authService.login(credentials);

    expect(api.post).toHaveBeenCalledWith('/auth/login', credentials);
    expect(result).toEqual(mockResponse);
  });

  it('should propagate api errors', async () => {
    const credentials = { correo: 'wrong@test.com', password: 'wrong' };
    const mockError = new Error('Invalid credentials');
    api.post.mockRejectedValue(mockError);

    await expect(authService.login(credentials)).rejects.toThrow('Invalid credentials');
  });
});

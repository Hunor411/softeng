import request from 'supertest';
import express from 'express';
import routesForClasses from '../routes/class.route.js';

jest.mock('../db/db.js', () => ({
  executeQuery: jest.fn(),
}));

import { executeQuery } from '../db/db.js';

const app = express();
app.use('/api/classes', routesForClasses);

describe('Class Routes', () => {
  beforeEach(() => {
    jest.clearAllMocks();
  });

  test('should define the route', () => {
    expect(routesForClasses).toBeDefined();
  });

  test('GET /api/classes should return all classes', async () => {
    executeQuery.mockResolvedValueOnce([
      { id: 1, name: 'Math' },
      { id: 2, name: 'Science' },
    ]);

    const response = await request(app).get('/api/classes');

    expect(response.statusCode).toBe(200);
    expect(response.body).toEqual([
      { id: 1, name: 'Math' },
      { id: 2, name: 'Science' },
    ]);
  });

  test('GET /api/classes/:id should return a class by ID', async () => {
    executeQuery.mockResolvedValueOnce([{ id: 1, name: 'Math' }]);

    const response = await request(app).get('/api/classes/1');

    expect(response.statusCode).toBe(200);
    expect(response.body).toEqual([{ id: 1, name: 'Math' }]);
  });

  test('GET /api/classes/:id should return 404 if class not found', async () => {
    executeQuery.mockResolvedValueOnce([]);

    const response = await request(app).get('/api/classes/99');

    expect(response.statusCode).toBe(404);
    expect(response.body).toEqual({ message: 'Class not found' });
  });
});

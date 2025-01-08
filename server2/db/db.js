import pg from 'pg'
const { Pool } = pg
import { validateEnvVariables } from '../validation/envVariables.validation.js';

validateEnvVariables();

const pool = new Pool({
  host: process.env.DB_HOST,
  port: parseInt(process.env.DB_PORT, 10),
  user: process.env.DB_USER,
  password: process.env.DB_PASSWORD,
  database: process.env.DB_NAME,
  max: 10,
});

export const executeQuery = async (query, options = []) => {
  try {
    const results = await pool.query(query, options);
    return results.rows;
  } catch (error) {
    console.error('Database query error:', error);
    throw error;
  }
};

export const testDbConnection = async () => {
  try {
    await pool.query("SELECT 1");
    console.log('Database connection successful');
  } catch (error) {
    console.error('Database connection failed: ', error);
    process.exit(1);
  }
};

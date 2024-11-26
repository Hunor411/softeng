import { executeQuery } from '../db.js';

export const getAllClasses = () => {
  const query = `
    SELECT * FROM class;
  `;

  return executeQuery(query);
};

export const getClassById = (id) => {
  const query = `
    SELECT *
    FROM class
    WHERE id = $1;
  `;

  return executeQuery(query, [id]);
};
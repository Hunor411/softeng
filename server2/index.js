import express from 'express';
import morgan from 'morgan';
import { testDbConnection } from './db/db.js';
import routesForCalsses from './routes/class.route.js';

const app = express();
const port = 8080;

morgan.token('date', () => new Date().toISOString().replace('T', ' ').split('.')[0].replaceAll('-', '/'));
const customFormat = ':date HTTP Method: :method, URI: :url';
app.use(morgan(customFormat));

app.use('/api/class', routesForCalsses);

testDbConnection().then(() => {
  app.listen(port, () => {
    console.log(`App listening on port ${port}`);
  });
});

process.on('SIGTERM', () => process.exit(1));
process.on('SIGINT', () => process.exit(1));

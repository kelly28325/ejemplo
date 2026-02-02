import { TypeOrmModuleOptions } from '@nestjs/typeorm';
import { Appointment } from 'src/appointments/entities/appointments.entity';

export function typeOrmConfig(): TypeOrmModuleOptions {
  return {
    type: 'mysql',
    host: process.env.DB_HOST ?? 'localhost',
    port: Number(process.env.DB_PORT ?? 3306),
    username: process.env.DB_USER ?? 'root',
    password: process.env.DB_PASSWORD ?? 'root',
    database: process.env.DB_NAME ?? 'appointments_db',
    entities: [Appointment],
    synchronize: true,
  };
}

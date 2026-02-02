import { Module } from '@nestjs/common';
import { TypeOrmModule } from '@nestjs/typeorm';
import { Appointment } from './entities/appointments.entity';
import { AppointmentsServices } from './services/appointments.service';
import { IndetityService } from 'src/external-services/identity.service';
import { AppointmentsController } from './controller/appointments.controller';

@Module({
  imports: [TypeOrmModule.forFeature([Appointment])],
  providers: [AppointmentsServices, IndetityService],
  controllers: [AppointmentsController],
})
export class AppointmentsModule {}

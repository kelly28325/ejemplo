import { Body, Controller, Delete, Get, Param, Post } from '@nestjs/common';
import { AppointmentsServices } from '../services/appointments.service';
import { AppointmentUpsertDto } from '../dto/appointment-upsert.dto';

@Controller('/api/appointments')
export class AppointmentsController {
  constructor(private readonly service: AppointmentsServices) {}

  @Get()
  findAll() {
    return this.service.findAll();
  }

  @Get(':id')
  findOne(@Param('id') id: string) {
    return this.service.findOne(id);
  }

  @Post()
  create(@Body() dto: AppointmentUpsertDto) {
    return this.service.create(dto);
  }

  @Delete(':id')
  remove(@Param(':id') id: string) {
    return this.service.remove(id);
  }
}

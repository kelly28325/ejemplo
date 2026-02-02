import { Injectable, BadRequestException, NotFoundException } from '@nestjs/common';
import { Repository } from 'typeorm';
import { Appointment } from '../entities/appointments.entity';
import { InjectRepository } from '@nestjs/typeorm';
import { AppointmentUpsertDto } from '../dto/appointment-upsert.dto';
import { IndetityService } from 'src/external-services/identity.service';

@Injectable()
export class AppointmentsServices {
  private readonly tzOffset = process.env.APPOINTMENTS_TZ_OFFSET ?? '-05:00';

  constructor(
    @InjectRepository(Appointment)
    private readonly repo: Repository<Appointment>,
    private readonly identity: IndetityService,
  ) {}

  private combineToDate(scheduledDate: string, scheduledTime: string): Date {
    const normalizedTime =
      scheduledTime.length === 5 ? `${scheduledTime}:00` : scheduledTime;

    const iso = `${scheduledDate}T${normalizedTime}${this.tzOffset}`;
    const d = new Date(iso);

    if (Number.isNaN(d.getTime())) {
      throw new BadRequestException(
        'Fecha/hora inválidas para scheduledDate/scheduledTime',
      );
    }
    return d;
  }

  async create(dto: AppointmentUpsertDto): Promise<Appointment> {
    //validacion remota
    await this.identity.getPatient(dto.patientId);
    await this.identity.getDoctor(dto.doctorId);

    const appt = this.repo.create({
      patientId: dto.patientId,
      doctorId: dto.doctorId,
      scheduledAt: this.combineToDate(dto.scheduledDate, dto.scheduledTime),
      reason: dto.reason,
      status: dto.status,
    });

    return this.repo.save(appt);
  }

  async findAll(): Promise<Appointment[]> {
    return this.repo.find({
      order: { scheduledAt: 'DESC' },
    });
  }

  async findOne(id: string): Promise<Appointment>{
    const appt = await this.repo.findOne({where:{id}});

    if(!appt) throw new NotFoundException(`Cita no existe : ${id}`);

    return appt;
  }

  async remove(id:string):Promise<{deleted:true}>{
    const existing = await this.findOne(id);
    await this.repo.remove(existing);
    return {deleted:true};
  }
}

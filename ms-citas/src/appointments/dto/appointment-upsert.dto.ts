import {
  IsEnum,
  IsNotEmpty,
  IsString,
  IsUUID,
  Matches,
  MaxLength,
} from 'class-validator';
import { AppointmentStatus } from '../entities/appointments.entity';

export class AppointmentUpsertDto {
  @IsUUID()
  patientId: string;

  @IsUUID()
  doctorId: string;

  //YYYY-MM-DDD
  @IsString()
  @Matches(/^\d{4}-\d{2}-\d{2}$/, { message: 'Debe ser YYYY-MM-DD' })
  scheduledDate: string;

  //HH:mm - HH:mm:ss
  @IsString()
  //@Matches()
  scheduledTime: string;

  @IsString()
  @IsNotEmpty()
  @MaxLength(250)
  reason: string;

  @IsEnum(AppointmentStatus)
  status: AppointmentStatus;
}

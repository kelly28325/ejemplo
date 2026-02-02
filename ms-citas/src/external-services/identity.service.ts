import {
  Injectable,
  NotFoundException,
  ServiceUnavailableException,
} from '@nestjs/common';
import { PersonResponse } from './identity.types';

@Injectable()
export class IndetityService {
  private readonly baseUrl = 'http://localhost:8080';
  private readonly timeoutMs = 4000;

  private async getOr404<T>(url: string): Promise<T> {
    const controller = new AbortController();
    const timer = setTimeout(() => controller.abort(), this.timeoutMs);

    try {
      const res = await fetch(url, { signal: controller.signal });

      if (res.status === 404)
        throw new NotFoundException(`No existe recurso en Identity: ${url}`);
      if (!res.ok)
        throw new ServiceUnavailableException(
          `Identity error: ${res.status} ${res.statusText}`,
        );

      return (await res.json()) as T;
    } catch (e: any) {
      if (e?.name === 'AbortError') {
        throw new ServiceUnavailableException(
          `Timeout consultando Identity (${this.timeoutMs}ms)`,
        );
      }
      throw e;
    } finally {
      clearTimeout(timer);
    }
  }

  getPatient(patientId: string): Promise<PersonResponse> {
    return this.getOr404<PersonResponse>(
      `${this.baseUrl}/api/pacientes/${patientId}`,
    );
  }

  getDoctor(doctorId: string): Promise<PersonResponse> {
    return this.getOr404<PersonResponse>(
      `${this.baseUrl}/api/doctors/${doctorId}`,
    );
  }
}

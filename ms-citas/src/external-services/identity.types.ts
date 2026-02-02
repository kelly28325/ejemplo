export type PersonResponse = {
  id: string;
  nombres: string;
  apellidos: string;
  email: string;
  telefono: string;
  personType: 'PATIENT' | 'DOCTOR';
};

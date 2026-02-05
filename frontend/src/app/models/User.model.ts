export interface User {
  id: string;
  name: string;
  surname: string;
  gender: string;
  birthdate: string;
  homeAddresses?: {
    road: string;
    number: number;
    city: string;
  }[];
  workAddresses?: {
    road: string;
    number: number;
    city: string;
  }[];
}
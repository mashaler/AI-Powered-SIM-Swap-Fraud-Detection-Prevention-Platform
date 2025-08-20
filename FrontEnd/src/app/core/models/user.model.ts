import { CommonModule } from '@angular/common';export interface User {
  id: number;
  username: string;
  email: string;
  phoneNumber: string;
  role: string;
  createdAt: Date;
  updatedAt: Date;
}
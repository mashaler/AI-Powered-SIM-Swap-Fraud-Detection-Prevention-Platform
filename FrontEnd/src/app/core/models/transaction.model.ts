import { CommonModule } from '@angular/common';export interface Transaction {
  id: number;
  userId: number;
  phoneNumber: string;
  amount: number;
  recipient: string;
  location: string;
  transactionType: string;
  riskLevel: string;
  fraudProbability: number;
  createdAt: Date;
}
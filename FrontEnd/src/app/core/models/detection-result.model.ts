import { CommonModule } from '@angular/common';export interface DetectionRequest {
  phoneNumber: string;
  amount: number;
  recipient: string;
  location: string;
  transactionType: string;
}

export interface DetectionResponse {
  riskLevel: string;
  fraudProbability: number;
  recommendations: string;
  timestamp?: Date;
}
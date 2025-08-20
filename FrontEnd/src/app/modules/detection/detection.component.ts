import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { DecimalPipe } from '@angular/common';
import { FraudDetectionService } from '../../core/services/fraud-detection.service';
import { NotificationService } from '../../core/services/notification.service';
import { DetectionResponse } from '../../core/models/detection-result.model';

@Component({
  selector: 'app-detection',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, DecimalPipe],
  templateUrl: './detection.component.html',
  styleUrls: ['./detection.component.css']
})
export class DetectionComponent implements OnInit {
  transactionForm: FormGroup;
  result: DetectionResponse | null = null;
  loading = false;
  submitted = false;

  constructor(
    private fb: FormBuilder,
    private fraudDetectionService: FraudDetectionService,
    private notificationService: NotificationService
  ) {
    this.transactionForm = this.fb.group({
      phoneNumber: ['', [Validators.required, Validators.pattern('^[0-9]{10}$')]],
      amount: ['', [Validators.required, Validators.min(0)]],
      recipient: ['', Validators.required],
      location: [''],
      transactionType: ['TRANSFER', Validators.required]
    });
  }

  ngOnInit() {}

  get f() { return this.transactionForm.controls; }

  onSubmit() {
    this.submitted = true;
    
    if (this.transactionForm.valid) {
      this.loading = true;
      this.fraudDetectionService.analyzeTransaction(this.transactionForm.value)
        .subscribe({
          next: (result) => {
            this.result = result;
            this.loading = false;
          },
          error: (error) => {
            this.notificationService.showError('Error analyzing transaction: ' + error.error?.message || error);
            this.loading = false;
          }
        });
    }
  }

  getRiskClass(riskLevel: string): string {
    switch (riskLevel) {
      case 'HIGH': return 'risk-high';
      case 'MEDIUM': return 'risk-medium';
      case 'LOW': return 'risk-low';
      default: return '';
    }
  }
}
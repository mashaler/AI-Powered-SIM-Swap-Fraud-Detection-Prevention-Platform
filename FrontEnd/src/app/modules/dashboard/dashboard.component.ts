import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { DecimalPipe, DatePipe } from '@angular/common';
import { AuthService } from '../../core/services/auth.service';
import { FraudDetectionService } from '../../core/services/fraud-detection.service';
import { DetectionResponse } from '../../core/models/detection-result.model';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink, DecimalPipe, DatePipe],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css']
})
export class DashboardComponent implements OnInit {
  currentUser: any;
  recentDetections: DetectionResponse[] = [];
  loading = true;

  constructor(
    private authService: AuthService,
    private fraudDetectionService: FraudDetectionService
  ) {
    this.currentUser = this.authService.currentUserValue;
  }

  ngOnInit() {
    this.loadDetectionHistory();
  }

  loadDetectionHistory() {
    this.fraudDetectionService.getDetectionHistory().subscribe({
      next: (detections) => {
        this.recentDetections = detections.slice(0, 5); // Get only the 5 most recent
        this.loading = false;
      },
      error: (error) => {
        console.error('Error loading detection history:', error);
        this.loading = false;
      }
    });
  }

  getRiskClass(riskLevel: string): string {
    switch (riskLevel) {
      case 'HIGH': return 'risk-high';
      case 'MEDIUM': return 'risk-medium';
      case 'LOW': return 'risk-low';
      default: return '';
    }
  }

  getRiskIcon(riskLevel: string): string {
    switch (riskLevel) {
      case 'HIGH': return '⚠️';
      case 'MEDIUM': return '🔸';
      case 'LOW': return '✅';
      default: return '';
    }
  }
}
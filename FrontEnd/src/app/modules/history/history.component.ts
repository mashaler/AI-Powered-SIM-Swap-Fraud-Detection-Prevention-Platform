import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { DecimalPipe, DatePipe } from '@angular/common';
import { FraudDetectionService } from '../../core/services/fraud-detection.service';
import { DetectionResponse } from '../../core/models/detection-result.model';

@Component({
  selector: 'app-history',
  standalone: true,
  imports: [CommonModule, FormsModule, DecimalPipe, DatePipe],
  templateUrl: './history.component.html',
  styleUrls: ['./history.component.css']
})
export class HistoryComponent implements OnInit {
  detections: DetectionResponse[] = [];
  loading = true;
  filteredDetections: DetectionResponse[] = [];
  filterRiskLevel = 'ALL';

  constructor(private fraudDetectionService: FraudDetectionService) {}

  ngOnInit() {
    this.loadDetectionHistory();
  }

  loadDetectionHistory() {
    this.fraudDetectionService.getDetectionHistory().subscribe({
      next: (detections) => {
        this.detections = detections;
        this.filteredDetections = detections;
        this.loading = false;
      },
      error: (error) => {
        console.error('Error loading detection history:', error);
        this.loading = false;
      }
    });
  }

  applyFilter() {
    if (this.filterRiskLevel === 'ALL') {
      this.filteredDetections = this.detections;
    } else {
      this.filteredDetections = this.detections.filter(
        d => d.riskLevel === this.filterRiskLevel
      );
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

  getRiskIcon(riskLevel: string): string {
    switch (riskLevel) {
      case 'HIGH': return '⚠️';
      case 'MEDIUM': return '🔸';
      case 'LOW': return '✅';
      default: return '';
    }
  }
}
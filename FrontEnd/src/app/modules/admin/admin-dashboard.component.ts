import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-dashboard.component.html',
  styleUrls: ['./admin-dashboard.component.css']
})
export class AdminDashboardComponent implements OnInit {
  activeTab = 'overview';
  stats = {
    totalTransactions: 1247,
    fraudDetected: 89,
    falsePositives: 12,
    accuracyRate: 92.5
  };
  
  recentAlerts = [
    { id: 1, phone: '1234567890', risk: 'HIGH', time: '2 minutes ago' },
    { id: 2, phone: '0987654321', risk: 'MEDIUM', time: '15 minutes ago' },
    { id: 3, phone: '5551234567', risk: 'HIGH', time: '1 hour ago' }
  ];

  constructor() { }

  ngOnInit() {
  }

  setActiveTab(tab: string) {
    this.activeTab = tab;
  }
}
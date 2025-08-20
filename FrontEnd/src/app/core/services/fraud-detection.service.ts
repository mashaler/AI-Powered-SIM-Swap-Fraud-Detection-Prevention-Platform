import { CommonModule } from '@angular/common';import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { DetectionRequest, DetectionResponse } from '../models/detection-result.model';

@Injectable({
  providedIn: 'root'
})
export class FraudDetectionService {

  constructor(private http: HttpClient) { }

  analyzeTransaction(request: DetectionRequest): Observable<DetectionResponse> {
    return this.http.post<DetectionResponse>(`${environment.apiUrl}/detection`, request);
  }

  getDetectionHistory(): Observable<DetectionResponse[]> {
    return this.http.get<DetectionResponse[]>(`${environment.apiUrl}/detection/history`);
  }
}
import { CommonModule } from '@angular/common';import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { HeaderComponent } from './shared/components/header/header.component';
import { FooterComponent } from './shared/components/footer/footer.component';
import { NotificationComponent } from './shared/components/notification/notification.component';

@Component({
  selector: 'app-root',
  standalone: true,  // ← Add this
  imports: [RouterOutlet, HeaderComponent, FooterComponent, NotificationComponent],  // ← Add imports
  templateUrl: './app.component.html',  // ← Keep this
  styleUrls: ['./app.component.css']    // ← Keep this
})
export class AppComponent {
  title = 'SIM Swap Fraud Detection';
}
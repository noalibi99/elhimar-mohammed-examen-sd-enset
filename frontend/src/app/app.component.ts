import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BeneficiairesComponent } from './beneficiaires.component';
import { VirementsComponent } from './virements.component';
import { ChatbotComponent } from './chatbot.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, BeneficiairesComponent, VirementsComponent, ChatbotComponent],
  template: `
    <header class="topbar">
      <div class="topbar-inner">
        <div class="brand">
          <div class="brand-badge">EB</div>
          <div>
            <h1>ENSET Bank</h1>
            <span>CQRS · Event Sourcing · MCP</span>
          </div>
        </div>
        <nav class="tabs">
          <button [class.active]="tab === 'beneficiaires'" (click)="tab = 'beneficiaires'">Bénéficiaires</button>
          <button [class.active]="tab === 'virements'" (click)="tab = 'virements'">Virements</button>
          <button [class.active]="tab === 'chatbot'" (click)="tab = 'chatbot'">Assistant IA</button>
        </nav>
      </div>
    </header>

    <main class="container">
      <app-beneficiaires *ngIf="tab === 'beneficiaires'"></app-beneficiaires>
      <app-virements *ngIf="tab === 'virements'"></app-virements>
      <app-chatbot *ngIf="tab === 'chatbot'"></app-chatbot>
    </main>
  `
})
export class AppComponent {
  tab: 'beneficiaires' | 'virements' | 'chatbot' = 'beneficiaires';
}

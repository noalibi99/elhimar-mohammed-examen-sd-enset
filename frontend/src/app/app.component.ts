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
    <div class="container">
      <div class="header">
        <h1>Banque POC — CQRS & MCP</h1>
        <div class="tabs">
          <button [class.active]="tab === 'beneficiaires'" (click)="tab = 'beneficiaires'">Bénéficiaires</button>
          <button [class.active]="tab === 'virements'" (click)="tab = 'virements'">Virements</button>
          <button [class.active]="tab === 'chatbot'" (click)="tab = 'chatbot'">Assistant IA</button>
        </div>
      </div>

      <app-beneficiaires *ngIf="tab === 'beneficiaires'"></app-beneficiaires>
      <app-virements *ngIf="tab === 'virements'"></app-virements>
      <app-chatbot *ngIf="tab === 'chatbot'"></app-chatbot>
    </div>
  `
})
export class AppComponent {
  tab: 'beneficiaires' | 'virements' | 'chatbot' = 'beneficiaires';
}

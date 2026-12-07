import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService } from './api.service';

interface ChatMessage {
  sender: 'user' | 'bot';
  text: string;
}

@Component({
  selector: 'app-chatbot',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <h2>Assistant Bancaire IA (MCP + DeepSeek)</h2>
      <div class="chat-box">
        <div *ngFor="let m of messages" class="msg" [ngClass]="m.sender">
          {{ m.text }}
        </div>
        <div *ngIf="loading" class="msg bot">Réflexion en cours...</div>
      </div>
      <form class="form-row" (ngSubmit)="send()">
        <input
          [(ngModel)]="query"
          name="query"
          placeholder="Posez une question (ex: Quels sont les virements exécutés ?)"
          [disabled]="loading"
          required
        />
        <button type="submit" class="primary" [disabled]="loading">Envoyer</button>
      </form>
    </div>
  `
})
export class ChatbotComponent {
  private api = inject(ApiService);
  query = '';
  loading = false;
  messages: ChatMessage[] = [
    { sender: 'bot', text: 'Bonjour ! Je peux consulter vos bénéficiaires et vos virements via MCP.' }
  ];

  send() {
    const q = this.query.trim();
    if (!q || this.loading) return;
    this.messages.push({ sender: 'user', text: q });
    this.query = '';
    this.loading = true;
    this.api.askChatbot(q).subscribe({
      next: (reply) => {
        this.messages.push({ sender: 'bot', text: reply });
        this.loading = false;
      },
      error: () => {
        this.messages.push({ sender: 'bot', text: 'Erreur de communication avec le chatbot.' });
        this.loading = false;
      }
    });
  }
}

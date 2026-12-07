import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, Beneficiaire, Virement } from './api.service';

@Component({
  selector: 'app-virements',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <div class="card-header">
        <h2>Nouveau Virement</h2>
      </div>
      <form class="form-grid" (ngSubmit)="create()">
        <div class="field">
          <label>Bénéficiaire</label>
          <select [(ngModel)]="form.beneficiaireId" name="beneficiaireId" required>
            <option value="" disabled>-- Choisir --</option>
            <option *ngFor="let b of beneficiaires" [value]="b.id">
              {{ b.nom }} {{ b.prenom }}
            </option>
          </select>
        </div>
        <div class="field">
          <label>RIB Source</label>
          <input [(ngModel)]="form.ribSource" name="ribSource" placeholder="RIB Source" required />
        </div>
        <div class="field">
          <label>Montant (&gt; 100 DH)</label>
          <input [(ngModel)]="form.montant" name="montant" type="number" placeholder="Montant" required />
        </div>
        <div class="field">
          <label>Description</label>
          <input [(ngModel)]="form.description" name="description" placeholder="Motif du virement" required />
        </div>
        <div class="field">
          <label>Type</label>
          <select [(ngModel)]="form.type" name="type">
            <option value="NORMAL">NORMAL</option>
            <option value="INSTANTANE">INSTANTANE</option>
          </select>
        </div>
        <button type="submit" class="primary">Créer</button>
      </form>
      <div *ngIf="message" class="alert alert-ok">{{ message }}</div>
      <div *ngIf="error" class="alert alert-err">{{ error }}</div>
    </div>

    <div class="card">
      <div class="card-header">
        <h2>Liste des Virements</h2>
        <span class="count-pill">{{ virements.length }} virements</span>
      </div>
      <table>
        <thead>
          <tr><th>Bénéficiaire</th><th>Description</th><th>Montant</th><th>Type</th><th>Statut</th><th>Actions</th></tr>
        </thead>
        <tbody>
          <tr *ngFor="let v of virements">
            <td><strong>{{ getBeneficiaireName(v.beneficiaireId) }}</strong></td>
            <td>{{ v.description }}</td>
            <td>{{ v.montant }} DH</td>
            <td>{{ v.type }}</td>
            <td><span class="badge" [ngClass]="v.statut || ''">{{ v.statut }}</span></td>
            <td>
              <ng-container *ngIf="v.statut === 'PENDING' && v.id">
                <button class="sm btn-ok" (click)="changeStatus(v.id, 'EXECUTED')">Exécuter</button>
                <button class="sm btn-warn" (click)="changeStatus(v.id, 'REJECTED')">Rejeter</button>
                <button class="sm btn-muted" (click)="changeStatus(v.id, 'CANCELED')">Annuler</button>
              </ng-container>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class VirementsComponent implements OnInit {
  private api = inject(ApiService);
  beneficiaires: Beneficiaire[] = [];
  virements: Virement[] = [];
  form: Virement = {
    beneficiaireId: '',
    ribSource: '111122223333444455556666',
    montant: 500,
    description: '',
    type: 'NORMAL'
  };
  message = '';
  error = '';

  ngOnInit() {
    this.api.getBeneficiaires().subscribe((data) => {
      this.beneficiaires = data;
      if (data.length > 0 && !this.form.beneficiaireId) {
        this.form.beneficiaireId = data[0].id || '';
      }
    });
    this.load();
  }

  load() {
    this.api.getVirements().subscribe({
      next: (data) => (this.virements = data),
      error: (err) => (this.error = err.error?.error || 'Erreur de chargement')
    });
  }

  getBeneficiaireName(id: string): string {
    const b = this.beneficiaires.find((item) => item.id === id);
    return b ? `${b.nom} ${b.prenom}` : id;
  }

  create() {
    this.message = '';
    this.error = '';
    this.api.createVirement(this.form).subscribe({
      next: (res) => {
        this.message = res.message;
        this.form.description = '';
        setTimeout(() => this.load(), 300);
      },
      error: (err) => (this.error = err.error?.error || 'Erreur lors de la création')
    });
  }

  changeStatus(id: string, statut: string) {
    this.message = '';
    this.error = '';
    this.api.updateVirementStatus(id, statut).subscribe({
      next: (res) => {
        this.message = res.message;
        setTimeout(() => this.load(), 300);
      },
      error: (err) => (this.error = err.error?.error || 'Transition refusée')
    });
  }
}

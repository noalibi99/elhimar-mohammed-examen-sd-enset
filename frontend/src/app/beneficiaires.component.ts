import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ApiService, Beneficiaire } from './api.service';

@Component({
  selector: 'app-beneficiaires',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <div class="card-header">
        <h2>Nouveau Bénéficiaire</h2>
      </div>
      <form class="form-grid" (ngSubmit)="create()">
        <div class="field">
          <label>Nom</label>
          <input [(ngModel)]="form.nom" name="nom" placeholder="Ex: Alami" required />
        </div>
        <div class="field">
          <label>Prénom</label>
          <input [(ngModel)]="form.prenom" name="prenom" placeholder="Ex: Sara" required />
        </div>
        <div class="field">
          <label>RIB (24 chiffres)</label>
          <input [(ngModel)]="form.rib" name="rib" placeholder="24 chiffres" required />
        </div>
        <div class="field">
          <label>Type</label>
          <select [(ngModel)]="form.type" name="type">
            <option value="PHYSIQUE">PHYSIQUE</option>
            <option value="MORALE">MORALE</option>
          </select>
        </div>
        <button type="submit" class="primary">Ajouter</button>
      </form>
      <div *ngIf="message" class="alert alert-ok">{{ message }}</div>
      <div *ngIf="error" class="alert alert-err">{{ error }}</div>
    </div>

    <div class="card">
      <div class="card-header">
        <h2>Liste des Bénéficiaires</h2>
        <span class="count-pill">{{ beneficiaires.length }} enregistrés</span>
      </div>
      <table>
        <thead>
          <tr><th>Nom</th><th>Prénom</th><th>RIB</th><th>Type</th></tr>
        </thead>
        <tbody>
          <tr *ngFor="let b of beneficiaires">
            <td><strong>{{ b.nom }}</strong></td>
            <td>{{ b.prenom }}</td>
            <td class="mono">{{ b.rib }}</td>
            <td><span class="badge" [ngClass]="b.type">{{ b.type }}</span></td>
          </tr>
        </tbody>
      </table>
    </div>
  `
})
export class BeneficiairesComponent implements OnInit {
  private api = inject(ApiService);
  beneficiaires: Beneficiaire[] = [];
  form: Beneficiaire = { nom: '', prenom: '', rib: '', type: 'PHYSIQUE' };
  message = '';
  error = '';

  ngOnInit() {
    this.load();
  }

  load() {
    this.api.getBeneficiaires().subscribe({
      next: (data) => (this.beneficiaires = data),
      error: (err) => (this.error = err.error?.error || 'Erreur de chargement')
    });
  }

  create() {
    this.message = '';
    this.error = '';
    this.api.createBeneficiaire(this.form).subscribe({
      next: (res) => {
        this.message = res.message;
        this.form = { nom: '', prenom: '', rib: '', type: 'PHYSIQUE' };
        setTimeout(() => this.load(), 300);
      },
      error: (err) => (this.error = err.error?.error || 'Erreur lors de la création')
    });
  }
}

import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Beneficiaire {
  id?: string;
  nom: string;
  prenom: string;
  rib: string;
  type: 'PHYSIQUE' | 'MORALE';
}

export interface Virement {
  id?: string;
  beneficiaireId: string;
  ribSource: string;
  montant: number;
  description: string;
  date?: string;
  type: 'NORMAL' | 'INSTANTANE';
  statut?: 'PENDING' | 'EXECUTED' | 'REJECTED' | 'CANCELED';
}

@Injectable({ providedIn: 'root' })
export class ApiService {
  private http = inject(HttpClient);
  private baseUrl = 'http://localhost:8080/api';

  getBeneficiaires(): Observable<Beneficiaire[]> {
    return this.http.get<Beneficiaire[]>(`${this.baseUrl}/beneficiaires/queries`);
  }

  createBeneficiaire(data: Beneficiaire): Observable<any> {
    return this.http.post(`${this.baseUrl}/beneficiaires/commands/create`, data);
  }

  getVirements(): Observable<Virement[]> {
    return this.http.get<Virement[]>(`${this.baseUrl}/virements/queries`);
  }

  createVirement(data: Virement): Observable<any> {
    return this.http.post(`${this.baseUrl}/virements/commands/create`, data);
  }

  updateVirementStatus(id: string, statut: string): Observable<any> {
    return this.http.put(`${this.baseUrl}/virements/commands/${id}/status`, { statut });
  }

  askChatbot(query: string): Observable<string> {
    return this.http.get(`${this.baseUrl}/chat`, {
      params: { query },
      responseType: 'text'
    });
  }
}

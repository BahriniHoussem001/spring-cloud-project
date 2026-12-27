
import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Alerte {
  id: number;
  type: string;
  message: string;
  niveauGravite: string;
  dateDetection: string;
}

export interface MesureAnalyse {
  id: number;
  sourceId: number;
  valeur: number;
  indicateur: string;
  date: string;
}

export interface Technicien {
  id: number;
  nom: string;
  specialite: string;
  disponibilite: boolean;
}

export interface Intervention {
  id: number;
  alerteId: number;
  technicienId: number | null;
  datePlanifiee: string | null;
  statut: string;
}

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  private readonly http = inject(HttpClient);

  private readonly surveillanceUrl = '/surveillance';
  private readonly maintenanceUrl = '/maintenance';

  // ===== ALERTES =====

  getAlertes(): Observable<Alerte[]> {
    return this.http.get<Alerte[]>(
      `${this.surveillanceUrl}/alertes`
    );
  }

  creerAlerte(
    alerte: Omit<Alerte, 'id'>
  ): Observable<string> {
    return this.http.post(
      `${this.surveillanceUrl}/alertes`,
      alerte,
      { responseType: 'text' }
    );
  }

  // ===== MESURES =====

  getMesures(): Observable<MesureAnalyse[]> {
    return this.http.get<MesureAnalyse[]>(
      `${this.surveillanceUrl}/mesures`
    );
  }

  creerMesure(
    mesure: Omit<MesureAnalyse, 'id'>
  ): Observable<string> {
    return this.http.post(
      `${this.surveillanceUrl}/mesures`,
      mesure,
      { responseType: 'text' }
    );
  }

  // ===== TECHNICIENS =====

  getTechniciens(): Observable<Technicien[]> {
    return this.http.get<Technicien[]>(
      `${this.maintenanceUrl}/techniciens`
    );
  }

  creerTechnicien(
    technicien: Omit<Technicien, 'id'>
  ): Observable<string> {
    return this.http.post(
      `${this.maintenanceUrl}/techniciens`,
      technicien,
      { responseType: 'text' }
    );
  }

  // ===== INTERVENTIONS =====

  getInterventions(): Observable<Intervention[]> {
    return this.http.get<Intervention[]>(
      `${this.maintenanceUrl}/interventions`
    );
  }

  planifierIntervention(
    id: number,
    datePlanifiee: string
  ): Observable<string> {
    return this.http.put(
      `${this.maintenanceUrl}/interventions/${id}/planifier`,
      { datePlanifiee },
      { responseType: 'text' }
    );
  }

  demarrerIntervention(id: number): Observable<string> {
    return this.http.put(
      `${this.maintenanceUrl}/interventions/${id}/demarrer`,
      null,
      { responseType: 'text' }
    );
  }

  cloturerIntervention(id: number): Observable<string> {
    return this.http.put(
      `${this.maintenanceUrl}/interventions/${id}/cloturer`,
      null,
      { responseType: 'text' }
    );
  }

  // ===== RATTRAPAGE OPENFEIGN =====

  rattraperAlertes(): Observable<string> {
    return this.http.post(
      `${this.maintenanceUrl}/interventions/rattrapage`,
      null,
      { responseType: 'text' }
    );
  }

}

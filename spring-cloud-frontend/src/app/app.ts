
import {
  Component,
  OnInit,
  inject,
  signal
} from '@angular/core';

import { DatePipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { forkJoin, Observable } from 'rxjs';

import {
  ApiService,
  Alerte,
  MesureAnalyse,
  Technicien,
  Intervention
} from './services/api.service';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [DatePipe, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit {

  private readonly apiService = inject(ApiService);

  readonly alertes = signal<Alerte[]>([]);
  readonly mesures = signal<MesureAnalyse[]>([]);
  readonly techniciens = signal<Technicien[]>([]);
  readonly interventions = signal<Intervention[]>([]);

  readonly chargement = signal(false);
  readonly enCours = signal(false);
  readonly erreur = signal('');
  readonly message = signal('');

  nouvelleAlerte = {
    type: '',
    message: '',
    niveauGravite: '',
    dateDetection: ''
  };

  nouvelleMesure = {
    sourceId: 1,
    valeur: 0,
    indicateur: '',
    date: ''
  };

  nouveauTechnicien = {
    nom: '',
    specialite: '',
    disponibilite: true
  };

  ngOnInit(): void {
    this.charger();
  }

  // ===== CHARGEMENT DES DONNÉES =====

  charger(): void {

    this.chargement.set(true);
    this.erreur.set('');

    forkJoin({
      alertes: this.apiService.getAlertes(),
      mesures: this.apiService.getMesures(),
      techniciens: this.apiService.getTechniciens(),
      interventions: this.apiService.getInterventions()
    }).subscribe({

      next: (resultat) => {
        this.alertes.set(resultat.alertes);
        this.mesures.set(resultat.mesures);
        this.techniciens.set(resultat.techniciens);
        this.interventions.set(resultat.interventions);
        this.chargement.set(false);
      },

      error: () => {
        this.erreur.set(
          'Impossible de récupérer les données depuis Gateway.'
        );
        this.chargement.set(false);
      }

    });
  }

  // ===== EXÉCUTION DES ACTIONS =====

  private executer(
    requete: Observable<string>,
    apresSucces?: () => void
  ): void {

    if (this.enCours()) {
      return;
    }

    this.enCours.set(true);
    this.erreur.set('');
    this.message.set('');

    requete.subscribe({

      next: (reponse) => {
        this.message.set(reponse);
        this.enCours.set(false);

        if (apresSucces) {
          apresSucces();
        }

        this.charger();
      },

      error: () => {
        this.erreur.set(
          'Opération échouée. Vérifie la requête et la console des microservices.'
        );
        this.enCours.set(false);
      }

    });
  }

  // ===== CRÉATION D'ALERTE =====

  ajouterAlerte(): void {

    this.executer(
      this.apiService.creerAlerte({
        ...this.nouvelleAlerte
      }),
      () => {
        this.nouvelleAlerte = {
          type: '',
          message: '',
          niveauGravite: '',
          dateDetection: ''
        };
      }
    );
  }

  // ===== CRÉATION DE MESURE =====

  ajouterMesure(): void {

    this.executer(
      this.apiService.creerMesure({
        ...this.nouvelleMesure
      }),
      () => {
        this.nouvelleMesure = {
          sourceId: 1,
          valeur: 0,
          indicateur: '',
          date: ''
        };
      }
    );
  }

  // ===== CRÉATION DE TECHNICIEN =====

  ajouterTechnicien(): void {

    this.executer(
      this.apiService.creerTechnicien({
        ...this.nouveauTechnicien
      }),
      () => {
        this.nouveauTechnicien = {
          nom: '',
          specialite: '',
          disponibilite: true
        };
      }
    );
  }

  // ===== WORKFLOW DES INTERVENTIONS =====

  planifier(id: number, datePlanifiee: string): void {

    if (!datePlanifiee) {
      this.erreur.set(
        'Sélectionne une date de planification.'
      );
      return;
    }

    this.executer(
      this.apiService.planifierIntervention(
        id,
        datePlanifiee
      )
    );
  }

  demarrer(id: number): void {

    this.executer(
      this.apiService.demarrerIntervention(id)
    );
  }

  cloturer(id: number): void {

    this.executer(
      this.apiService.cloturerIntervention(id)
    );
  }

  // ===== RATTRAPAGE =====

  rattraper(): void {

    this.executer(
      this.apiService.rattraperAlertes()
    );
  }

}

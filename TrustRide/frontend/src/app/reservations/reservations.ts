import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DataService } from '../data.service';
import { RouterModule } from '@angular/router';


@Component({
  selector: 'app-reservations',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './reservations.html',
  styleUrls: ['./reservations.css']
})
export class Reservations implements OnInit {
  reservations: any[] = [];
  errorMessage = '';
  loading = true; // ⚡ indicador de loading

  constructor(private dataService: DataService) {}

  ngOnInit(): void {
    this.dataService.getAll('reservation').subscribe({
      next: (res: any) => { this.reservations = res.contents; this.errorMessage = ''; this.loading = false;},
      error: (err) => { this.errorMessage = err.status === 401 ? 'Erro: Unauthorized. Faça login novamente.' : 'Erro ao carregar os dados.'; this.loading = false;}
    });
  }
}

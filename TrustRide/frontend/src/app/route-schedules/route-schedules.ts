import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DataService } from '../data.service';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-route-schedules',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './route-schedules.html',
  styleUrls: ['./route-schedules.css']
})
export class RouteSchedules implements OnInit {
  schedules: any[] = [];
  errorMessage = '';
  loading = true; // ⚡ indicador de loading

  constructor(private dataService: DataService) {}

  ngOnInit(): void {
    this.dataService.getAll('routeSchedule').subscribe({
      next: (res: any) => { this.schedules = res.contents; this.errorMessage = ''; this.loading = false;},
      error: (err) => { this.errorMessage = err.status === 401 ? 'Erro: Unauthorized. Faça login novamente.' : 'Erro ao carregar os dados.'; this.loading = false;}
    });
  }
}

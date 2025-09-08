import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DataService } from '../data.service';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-rides-routes',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './rides-routes.html',
  styleUrls: ['./rides-routes.css']
})
export class RidesRoutes implements OnInit {
  routes: any[] = [];
  errorMessage = '';
  loading = true; // ⚡ indicador de loading

  constructor(private dataService: DataService) {}

  ngOnInit(): void {
    this.dataService.getAll('route').subscribe({
      next: (res: any) => { this.routes = res.contents; this.errorMessage = ''; this.loading = false;},
      error: (err) => { this.errorMessage = err.status === 401 ? 'Erro: Unauthorized. Faça login novamente.' : 'Erro ao carregar os dados.'; }
    });
  }
}

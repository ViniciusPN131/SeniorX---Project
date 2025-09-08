import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DataService } from '../data.service';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-ride-groups',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './ride-groups.html',
  styleUrls: ['./ride-groups.css']
})
export class RideGroups implements OnInit {
  groups: any[] = [];
  errorMessage = '';
  loading = true; // ⚡ indicador de loading

  constructor(private dataService: DataService) {}

  ngOnInit(): void {
    this.dataService.getAll('rideGroup').subscribe({
      next: (res: any) => { this.groups = res.contents; this.errorMessage = ''; this.loading = false;},
      error: (err) => { this.errorMessage = err.status === 401 ? 'Erro: Unauthorized. Faça login novamente.' : 'Erro ao carregar os dados.'; this.loading = false;}
    });
  }
}

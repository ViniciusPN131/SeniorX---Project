import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { DataService } from '../data.service';

@Component({
  selector: 'app-users',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './app-users.html',
  styleUrls: ['./app-users.css']
})
export class AppUsers implements OnInit {

  users: any[] = [];
  errorMessage = '';
  loading = true; // ⚡ indicador de loading

  constructor(private dataService: DataService) {}

  ngOnInit(): void {
    this.loading = true;
    this.dataService.getAll('appUser').subscribe({
      next: (res: any) => {
        this.users = res.contents;
        this.errorMessage = '';
        this.loading = false;
      },
      error: (err: any) => {
        this.errorMessage = err.status === 401
          ? 'Erro: Unauthorized. Faça login novamente.'
          : 'Erro ao carregar os dados.';
        this.loading = false;
      }
    });
  }
}

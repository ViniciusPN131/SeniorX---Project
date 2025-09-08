import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DataService } from '../data.service';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-validations',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './validations.html',
  styleUrls: ['./validations.css']
})
export class Validations implements OnInit {
  validations: any[] = [];
  errorMessage = '';
  loading = true; // ⚡ indicador de loading

  constructor(private dataService: DataService) {}

  ngOnInit(): void {
    this.dataService.getAll('validation').subscribe({
      next: (res: any) => {
        this.validations = res.contents;
        this.errorMessage = '';
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        if (err.status === 401) {
          this.errorMessage = 'Erro: Unauthorized. Faça login novamente.';
        } else {
          this.errorMessage = 'Erro ao carregar os dados.';
        }
        this.loading = false;
      }
    });
  }
}

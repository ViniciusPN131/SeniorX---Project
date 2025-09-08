import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DataService } from '../data.service';
import { RouterModule } from '@angular/router';


@Component({
  selector: 'app-addresses',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './addresses.html',
  styleUrls: ['./addresses.css']
})
export class Addresses implements OnInit {
  addresses: any[] = [];
  errorMessage = '';
  loading = true; // ⚡ indicador de loading

  constructor(private dataService: DataService) {}

  ngOnInit(): void {
    this.loading = true;
    this.dataService.getAll('address').subscribe({
      next: (res: any) => { this.addresses = res.contents; this.errorMessage = ''; this.loading = false;},
      error: (err) => { this.errorMessage = err.status === 401 ? 'Erro: Unauthorized. Faça login novamente.' : 'Erro ao carregar os dados.'; this.loading = false;}
    });
  }
}

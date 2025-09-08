import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient, provideHttpClient } from '@angular/common/http';
import { RouterModule, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class Login {
  username = 'admin@vinicius-nunes.com.br';
  password = 'Senha1!';
  error = '';

  constructor(private http: HttpClient, private router: Router) {}

  login() {
    const payload = { username: this.username, password: this.password };
    this.http.post('https://cloud-leaf.senior.com.br/t/senior.com.br/bridge/1.0/rest/platform/authentication/actions/login', payload)
      .subscribe({
        next: (res: any) => {
          // Parse jsonToken
          const tokenData = JSON.parse(res.jsonToken);
          const accessToken = tokenData.access_token;
          // Salvar token localmente
          localStorage.setItem('access_token', accessToken);
          // Redirecionar para home
          this.router.navigate(['/']);
        },
        error: (err) => {
          console.error(err);
          this.error = 'Erro ao autenticar';
        }
      });
  }
}

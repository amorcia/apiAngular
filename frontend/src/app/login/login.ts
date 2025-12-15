import { Component } from '@angular/core';
import { AuthService } from '../services/auth-service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  template: `
    <div class="h-screen flex-center bg-light">
      <div class="card" style="width: 100%; max-width: 400px;">
        <h2 class="text-center mb-4">Iniciar Sesión</h2>

        <div *ngIf="error" class="alert alert-danger" style="color: red; margin-bottom: 1rem; text-align: center;">
          {{ error }}
        </div>

        <form (ngSubmit)="login()">
          <div class="form-group">
            <label class="form-label">Email</label>
            <input [(ngModel)]="email" name="email" type="email" class="form-control" placeholder="nombre@ejemplo.com" required>
          </div>

          <div class="form-group">
            <label class="form-label">Contraseña</label>
            <input [(ngModel)]="password" name="password" type="password" class="form-control" placeholder="••••••••" required>
          </div>

          <button type="submit" class="btn btn-primary" style="width: 100%; margin-top: 1rem;">Entrar</button>
        </form>

        <p class="text-center mt-4 text-muted" style="font-size: 0.9rem;">
          ¿No tienes cuenta? <a routerLink="/register">Regístrate</a>
        </p>
      </div>
    </div>
  `,
  standalone: false
})
export class LoginComponent {
  email = '';
  password = '';
  error = '';

  constructor(private authService: AuthService, private router: Router) { }

  login() {
    this.authService.login({ email: this.email, password: this.password })
      .subscribe({
        next: () => {
          this.router.navigate(['/tasks']);
        },
        error: () => {
          this.error = 'Credenciales incorrectas';
        }
      });
  }
}

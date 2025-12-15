import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../services/auth-service';

@Component({
  selector: 'app-register',
  template: `
    <div class="h-screen flex-center bg-light">
      <div class="card" style="width: 100%; max-width: 400px;">
        <h2 class="text-center mb-4">Crear Cuenta</h2>
        
        <div *ngIf="error" class="alert alert-danger" style="color: red; margin-bottom: 1rem; text-align: center;">
          {{ error }}
        </div>

        <form (ngSubmit)="onSubmit()">
          <div class="form-group">
            <label class="form-label">Nombre Completo</label>
            <input [(ngModel)]="nombre" name="nombre" class="form-control" placeholder="Ej. Juan Pérez" required>
          </div>

          <div class="form-group">
            <label class="form-label">Email</label>
            <input [(ngModel)]="email" name="email" type="email" class="form-control" placeholder="nombre@ejemplo.com" required>
          </div>

          <div class="form-group">
            <label class="form-label">Contraseña</label>
            <input [(ngModel)]="password" name="password" type="password" class="form-control" placeholder="••••••••" required>
          </div>

          <button type="submit" class="btn btn-primary" style="width: 100%; margin-top: 1rem;">Registrarse</button>
        </form>

        <p class="text-center mt-4 text-muted" style="font-size: 0.9rem;">
          ¿Ya tienes cuenta? <a routerLink="/login">Inicia Sesión</a>
        </p>
      </div>
    </div>
  `,
  standalone: false
})
export class RegisterComponent {
  nombre = '';
  email = '';
  password = '';
  error = '';

  constructor(private authService: AuthService, private router: Router) { }

  onSubmit() {
    this.authService.register({
      nombre: this.nombre,
      email: this.email,
      password: this.password,
      rolId: 2 // User
    }).subscribe({
      next: () => {
        this.router.navigate(['/login']);
      },
      error: (err) => {
        console.error('Registration error:', err);
        if (err.error && typeof err.error === 'object') {
          this.error = err.error.message || err.error.error || JSON.stringify(err.error);
        } else if (typeof err.error === 'string') {
          this.error = err.error;
        } else {
          this.error = 'Error al registrarse. Inténtelo de nuevo.';
        }
      }
    });
  }
}

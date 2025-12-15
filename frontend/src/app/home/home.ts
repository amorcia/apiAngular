import { Component } from '@angular/core';

@Component({
    selector: 'app-home',
    template: `
    <div class="h-screen flex-center bg-gradient">
      <div class="card text-center" style="max-width: 500px; padding: 3rem;">
        <h1 style="color: var(--primary-color); margin-bottom: 0.5rem; font-size: 2.5rem;">TaskFlow</h1>
        <p class="text-muted mb-4" style="font-size: 1.1rem;">Gestión profesional de proyectos y tareas.</p>
        
        <div style="display: flex; gap: 1rem; justify-content: center; margin-top: 2rem;">
          <a routerLink="/login" class="btn btn-primary" style="min-width: 120px;">Iniciar Sesión</a>
          <a routerLink="/register" class="btn btn-secondary" style="min-width: 120px;">Registrarse</a>
        </div>
      </div>
    </div>
  `,
    styles: [`
    .bg-gradient {
        background: linear-gradient(135deg, #f8fafc 0%, #e0e7ff 100%);
    }
  `],
    standalone: false
})
export class HomeComponent { }

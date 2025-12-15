import { Component, OnInit } from '@angular/core';
import { TaskService } from '../services/task-service';
import { AuthService } from '../services/auth-service';

@Component({
  selector: 'app-tasks',
  template: `
    <div class="app-layout">
      <!-- Sidebar Mockup -->
      <aside class="sidebar">
        <h2 style="color: white; margin-bottom: 2rem;">TaskFlow</h2>
        <nav>
          <a class="nav-item active">Mis Tareas</a>
          <a class="nav-item">Proyectos</a>
          <a class="nav-item">Equipo</a>
        </nav>
      </aside>

      <!-- Main Content -->
      <main class="main-content">
        <header class="top-bar">
          <h3>Mis Tareas</h3>
          <button (click)="logout()" class="btn btn-secondary">Cerrar Sesión</button>
        </header>

        <div class="container" style="padding: 0;">
          <!-- Add Task Card -->
          <div class="card mb-4 new-task-card">
            <div style="display: flex; gap: 10px;">
              <input [(ngModel)]="newTaskTitle" class="form-control" placeholder="Nueva tarea..." (keyup.enter)="addTask()">
              <button (click)="addTask()" class="btn btn-primary">Añadir</button>
            </div>
          </div>

          <!-- Task List -->
          <div class="task-grid">
            <div *ngFor="let task of tasks" class="card task-card">
              <div class="task-info">
                <span class="task-title">{{ task.titulo }}</span>
                <span class="task-date text-muted">{{ task.fechaCreacion | date:'shortDate' }}</span>
              </div>
              <div class="task-actions">
                <span class="status-badge">Pendiente</span>
                <button (click)="deleteTask(task.id)" class="btn btn-danger btn-sm" style="padding: 0.25rem 0.5rem; font-size: 0.75rem;">Eliminar</button>
              </div>
            </div>
            
            <div *ngIf="tasks.length === 0" class="text-center text-muted" style="padding: 2rem;">
              No hay tareas pendientes. ¡Buen trabajo!
            </div>
          </div>
        </div>
      </main>
    </div>
  `,
  styles: [`
    .app-layout { display: flex; min-height: 100vh; }
    .sidebar { width: 250px; background-color: #1e293b; color: white; padding: 1.5rem; display: flex; flex-direction: column; }
    .nav-item { display: block; padding: 0.75rem 1rem; color: #94a3b8; border-radius: 6px; margin-bottom: 0.5rem; cursor: pointer; }
    .nav-item:hover, .nav-item.active { background-color: #334155; color: white; }
    
    .main-content { flex: 1; background-color: #f8fafc; padding: 2rem; }
    .top-bar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 2rem; padding-bottom: 1rem; border-bottom: 1px solid #e2e8f0; }
    
    .task-grid { display: grid; gap: 1rem; }
    .task-card { display: flex; justify-content: space-between; align-items: center; transition: transform 0.2s; }
    .task-card:hover { transform: translateY(-2px); box-shadow: 0 10px 15px -3px rgb(0 0 0 / 0.1); }
    .task-title { font-weight: 600; font-size: 1.1rem; }
    .status-badge { background: #e0e7ff; color: #4338ca; padding: 0.25rem 0.75rem; border-radius: 9999px; font-size: 0.75rem; font-weight: 600; margin-right: 1rem; }
  `],
  standalone: false
})
export class TasksComponent implements OnInit {
  tasks: any[] = [];
  newTaskTitle = '';

  constructor(private taskService: TaskService, private authService: AuthService) { }

  ngOnInit() {
    this.loadTasks();
  }

  loadTasks() {
    this.taskService.getTasks().subscribe(data => this.tasks = data);
  }

  addTask() {
    if (!this.newTaskTitle.trim()) return;
    const task = { titulo: this.newTaskTitle, descripcion: '' };
    this.taskService.createTask(task).subscribe(() => {
      this.newTaskTitle = '';
      this.loadTasks();
    });
  }

  deleteTask(id: number) {
    this.taskService.deleteTask(id).subscribe(() => this.loadTasks());
  }

  logout() {
    this.authService.logout();
  }
}

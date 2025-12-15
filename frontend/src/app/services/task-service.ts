import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
    providedIn: 'root'
})
export class TaskService {
    private apiUrl = 'http://localhost:8081/tareas';

    constructor(private http: HttpClient) { }

    getTasks(): Observable<any[]> {
        return this.http.get<any[]>(this.apiUrl);
    }

    createTask(task: any): Observable<any> {
        return this.http.post<any>(this.apiUrl, task);
    }

    deleteTask(id: number): Observable<any> {
        return this.http.delete(`${this.apiUrl}/${id}`);
    }
}

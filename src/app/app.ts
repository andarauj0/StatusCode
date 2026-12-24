
import { Component, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {

  private http = inject(HttpClient);

  resultado = signal('');

  consultarStatus(codigo: number) {
    this.http.get(`/api/v1/statuscode/${codigo}`, {
      responseType: 'text',
      observe: 'response'
    }).subscribe({
      next: (response) => {
        this.resultado.set(
          `${response.status} - ${response.body || 'Sem conteúdo'}`
        );
      },
      error: (erro) => {
        this.resultado.set(`Erro HTTP: ${erro.status}`);
      }
    });
  }
}
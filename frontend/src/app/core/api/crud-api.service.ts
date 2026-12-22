import { HttpClient } from '@angular/common/http';
import { inject } from '@angular/core';
import { API_BASE_URL } from './api.config';

export abstract class CrudApiService<TResponse, TRequest> {
  protected readonly http = inject(HttpClient);
  protected readonly baseUrl = inject(API_BASE_URL);
  protected abstract readonly endpoint: string;
  list() { return this.http.get<TResponse[]>(`${this.baseUrl}/${this.endpoint}`); }
  getById(id: number) { return this.http.get<TResponse>(`${this.baseUrl}/${this.endpoint}/${id}`); }
  create(request: TRequest) { return this.http.post<TResponse>(`${this.baseUrl}/${this.endpoint}`, request); }
  update(id: number, request: TRequest) { return this.http.put<TResponse>(`${this.baseUrl}/${this.endpoint}/${id}`, request); }
  delete(id: number) { return this.http.delete<void>(`${this.baseUrl}/${this.endpoint}/${id}`); }
}

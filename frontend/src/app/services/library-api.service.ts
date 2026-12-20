import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class LibraryApiService {
  private apiUrl = '/api';

  constructor(private http: HttpClient) {}

  // Dashboard
  getDashboard(): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/dashboard`);
  }

  // Books
  getBooks(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/books`);
  }

  addBook(book: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/books`, book);
  }

  updateBook(id: number, book: any): Observable<any> {
    return this.http.put<any>(`${this.apiUrl}/books/${id}`, book);
  }

  deleteBook(id: number): Observable<any> {
    return this.http.delete<any>(`${this.apiUrl}/books/${id}`);
  }

  // Members
  getMembers(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/members`);
  }

  addMember(member: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/members`, member);
  }

  updateMember(id: number, member: any): Observable<any> {
    return this.http.put<any>(`${this.apiUrl}/members/${id}`, member);
  }

  deleteMember(id: number): Observable<any> {
    return this.http.delete<any>(`${this.apiUrl}/members/${id}`);
  }

  // Book Copies
  getBookCopies(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/book-copies`);
  }

  addBookCopy(copy: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/book-copies`, copy);
  }

  updateBookCopy(id: number, copy: any): Observable<any> {
    return this.http.put<any>(`${this.apiUrl}/book-copies/${id}`, copy);
  }

  deleteBookCopy(id: number): Observable<any> {
    return this.http.delete<any>(`${this.apiUrl}/book-copies/${id}`);
  }

  // Loans
  getLoans(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/loans`);
  }

  addLoan(loan: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/loans`, loan);
  }

  issueLoan(data: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/loans/issue`, data);
  }

  updateLoan(id: number, loan: any): Observable<any> {
    return this.http.put<any>(`${this.apiUrl}/loans/${id}`, loan);
  }

  returnLoan(id: number, damaged: boolean): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/loans/${id}/return`, {
      damaged: damaged,
    });
  }

  getOverdueLoans(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/loans/overdue`);
  }

  deleteLoan(id: number): Observable<any> {
    return this.http.delete<any>(`${this.apiUrl}/loans/${id}`);
  }

  // Reservations
  getReservations(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/reservations`);
  }

  addReservation(reservation: any): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/reservations`, reservation);
  }

  updateReservation(id: number, reservation: any): Observable<any> {
    return this.http.put<any>(
      `${this.apiUrl}/reservations/${id}`,
      reservation
    );
  }

  deleteReservation(id: number): Observable<any> {
    return this.http.delete<any>(`${this.apiUrl}/reservations/${id}`);
  }

  cancelReservation(id: number): Observable<any> {
    return this.http.post<any>(
      `${this.apiUrl}/reservations/${id}/cancel`,
      {}
    );
  }
}
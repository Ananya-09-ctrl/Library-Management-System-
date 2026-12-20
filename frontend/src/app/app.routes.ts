import { Routes } from '@angular/router';
import { DashboardComponent } from './pages/dashboard/dashboard.component';
import { BooksComponent } from './pages/books/books.component';
import { MembersComponent } from './pages/members/members.component';
import { BookCopiesComponent } from './pages/book-copies/book-copies.component';
import { LoansComponent } from './pages/loans/loans.component';
import { ReservationsComponent } from './pages/reservations/reservations.component';

export const routes: Routes = [
  { path: '', component: DashboardComponent },
  { path: 'books', component: BooksComponent },
  { path: 'members', component: MembersComponent },
  { path: 'book-copies', component: BookCopiesComponent },
  { path: 'loans', component: LoansComponent },
  { path: 'reservations', component: ReservationsComponent },
  { path: '**', redirectTo: '' }
];
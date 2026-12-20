import { Component, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { LibraryApiService } from '../../services/library-api.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [RouterLink],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit {

  totalBooks = 0;
  totalCopies = 0;
  totalMembers = 0;
  availableCopies = 0;
  activeLoans = 0;
  overdueLoans = 0;
  activeReservations = 0;

  constructor(private libraryApi: LibraryApiService) {}

  ngOnInit(): void {
    this.libraryApi.getDashboard().subscribe({
      next: (data) => {
        this.totalBooks = data.totalBooks;
        this.totalCopies = data.totalCopies;
        this.totalMembers = data.totalMembers;
        this.availableCopies = data.availableCopies;
        this.activeLoans = data.activeLoans;
        this.overdueLoans = data.overdueCount;
        this.activeReservations = data.activeReservations;
      },
      error: (error) => {
        console.error('Dashboard loading failed:', error);
      }
    });
  }
}
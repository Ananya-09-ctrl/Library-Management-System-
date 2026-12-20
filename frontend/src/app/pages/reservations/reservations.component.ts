import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { LibraryApiService } from '../../services/library-api.service';

@Component({
  selector: 'app-reservations',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './reservations.component.html',
  styleUrl: './reservations.component.css'
})
export class ReservationsComponent implements OnInit {

  showForm = false;
  editingIndex: number | null = null;

  newReservation: any = {
    bookId: '',
    memberId: '',
    reservationDate: '',
    expiryDate: '',
    reservationStatus: 'ACTIVE'
  };

  reservations: any[] = [];
  searchText = '';
  selectedStatus = 'All Reservations';

  constructor(private libraryApi: LibraryApiService) {}

  ngOnInit(): void {
    this.loadReservations();
  }

  loadReservations(): void {
    this.libraryApi.getReservations().subscribe({
      next: (data) => {
        this.reservations = data;
      },
      error: (error) => {
        console.error('Unable to load reservations:', error);
        alert('Unable to load reservations.');
      }
    });
  }

  get filteredReservations(): any[] {
    return this.reservations.filter(reservation => {
      const matchesSearch =
        (reservation.bookId + ' ' + reservation.memberId)
          .toLowerCase()
          .includes(this.searchText.toLowerCase());

      const matchesStatus =
        this.selectedStatus === 'All Reservations' ||
        reservation.reservationStatus === this.selectedStatus;

      return matchesSearch && matchesStatus;
    });
  }

  openForm(): void {
    this.showForm = true;
    this.editingIndex = null;
    this.resetForm();
  }

  closeForm(): void {
    this.showForm = false;
    this.editingIndex = null;
    this.resetForm();
  }

  addReservation(): void {

    const reservationData = {
      bookId: Number(this.newReservation.bookId),
      memberId: Number(this.newReservation.memberId),
      reservationDate: this.newReservation.reservationDate,
      expiryDate: this.newReservation.expiryDate,
      reservationStatus: this.newReservation.reservationStatus
    };

    if (this.editingIndex !== null) {

      const reservationId =
        this.reservations[this.editingIndex].reservationId;

      this.libraryApi.updateReservation(
        reservationId,
        reservationData
      ).subscribe({
        next: () => {
          alert('Reservation updated successfully!');
          this.loadReservations();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to update reservation.');
        }
      });

    } else {

      this.libraryApi.addReservation(reservationData).subscribe({
        next: () => {
          alert('Reservation added successfully!');
          this.loadReservations();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to add reservation.');
        }
      });

    }
  }

  editReservation(index: number): void {
    const reservation = this.filteredReservations[index];

    this.editingIndex = this.reservations.indexOf(reservation);
    this.newReservation = { ...reservation };
    this.showForm = true;
  }

  deleteReservation(index: number): void {
    const reservation = this.filteredReservations[index];

    if (confirm('Are you sure you want to cancel this reservation?')) {
      this.libraryApi.cancelReservation(
        reservation.reservationId
      ).subscribe({
        next: () => {
          alert('Reservation cancelled successfully!');
          this.loadReservations();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to cancel reservation.');
        }
      });
    }
  }

  resetForm(): void {
    this.newReservation = {
      bookId: '',
      memberId: '',
      reservationDate: '',
      expiryDate: '',
      reservationStatus: 'ACTIVE'
    };
  }
}
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { LibraryApiService } from '../../services/library-api.service';

@Component({
  selector: 'app-loans',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './loans.component.html',
  styleUrl: './loans.component.css'
})
export class LoansComponent implements OnInit {

  showForm = false;
  editingIndex: number | null = null;

  newLoan: any = {
    loanNumber: '',
    copyId: '',
    memberId: '',
    issueDate: '',
    dueDate: '',
    returnDate: '',
    loanStatus: 'ISSUED'
  };

  loans: any[] = [];
  searchText = '';
  selectedStatus = 'All Loans';

  constructor(private libraryApi: LibraryApiService) {}

  ngOnInit(): void {
    this.loadLoans();
  }

  loadLoans(): void {
    this.libraryApi.getLoans().subscribe({
      next: (data) => {
        this.loans = data;
      },
      error: (error) => {
        console.error('Unable to load loans:', error);
        alert('Unable to load loans.');
      }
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

  addLoan(): void {

    if (this.editingIndex !== null) {
      const loanId = this.loans[this.editingIndex].loanId;

      this.libraryApi.updateLoan(loanId, this.newLoan).subscribe({
        next: () => {
          alert('Loan updated successfully!');
          this.loadLoans();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to update loan.');
        }
      });

    } else {

      const loanData = {
        copyId: Number(this.newLoan.copyId),
        memberId: Number(this.newLoan.memberId)
      };

      this.libraryApi.issueLoan(loanData).subscribe({
        next: () => {
          alert('Book issued successfully!');
          this.loadLoans();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to issue book.');
        }
      });
    }
  }

  editLoan(index: number): void {
    this.editingIndex = index;
    this.newLoan = { ...this.loans[index] };
    this.showForm = true;
  }

  deleteLoan(index: number): void {
    const loan = this.loans[index];

    if (confirm('Are you sure you want to delete this loan?')) {
      this.libraryApi.deleteLoan(loan.loanId).subscribe({
        next: () => {
          alert('Loan deleted successfully!');
          this.loadLoans();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to delete loan.');
        }
      });
    }
  }

  returnBook(index: number): void {
    const loan = this.loans[index];

    if (confirm('Confirm that this book has been returned?')) {
      this.libraryApi.returnLoan(loan.loanId, false).subscribe({
        next: () => {
          alert('Book returned successfully!');
          this.loadLoans();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to return book.');
        }
      });
    }
  }

  resetForm(): void {
    this.newLoan = {
      loanNumber: '',
      copyId: '',
      memberId: '',
      issueDate: '',
      dueDate: '',
      returnDate: '',
      loanStatus: 'ISSUED'
    };
  }
}
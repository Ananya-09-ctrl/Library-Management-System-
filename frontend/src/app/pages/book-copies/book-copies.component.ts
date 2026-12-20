import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { LibraryApiService } from '../../services/library-api.service';

@Component({
  selector: 'app-book-copies',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './book-copies.component.html',
  styleUrl: './book-copies.component.css',
})
export class BookCopiesComponent implements OnInit {
  showForm = false;
  editingIndex: number | null = null;
  searchText = '';
  selectedStatus = 'All Status';
  statusFilter = 'ALL';

  newCopy: any = {
    bookId: '',
    accessionNumber: '',
    shelfLocation: '',
    copyStatus: 'AVAILABLE',
    conditionNotes: '',
  };

  copies: any[] = [];

  constructor(private libraryApi: LibraryApiService) {}

  ngOnInit(): void {
    this.loadCopies();
  }

  loadCopies(): void {
    this.libraryApi.getBookCopies().subscribe({
      next: (data) => {
        this.copies = data;
      },
      error: (error) => {
        console.error('Unable to load book copies:', error);
        alert('Unable to load book copies.');
      },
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

  addCopy(): void {
    const copyData = {
      ...this.newCopy,
      bookId: Number(this.newCopy.bookId),
    };

    if (this.editingIndex !== null) {
      const copyId = this.copies[this.editingIndex].copyId;

      this.libraryApi.updateBookCopy(copyId, copyData).subscribe({
        next: () => {
          alert('Book copy updated successfully!');
          this.loadCopies();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to update book copy.');
        },
      });
    } else {
      this.libraryApi.addBookCopy(copyData).subscribe({
        next: () => {
          alert('Book copy added successfully!');
          this.loadCopies();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to add book copy.');
        },
      });
    }
  }

  editCopy(index: number): void {
    this.editingIndex = index;
    this.newCopy = { ...this.copies[index] };
    this.showForm = true;
  }

  deleteCopy(index: number): void {
    const copy = this.copies[index];

    if (confirm('Are you sure you want to delete this book copy?')) {
      this.libraryApi.deleteBookCopy(copy.copyId).subscribe({
        next: () => {
          alert('Book copy deleted successfully!');
          this.loadCopies();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to delete book copy.');
        },
      });
    }
  }

  resetForm(): void {
    this.newCopy = {
      bookId: '',
      accessionNumber: '',
      shelfLocation: '',
      copyStatus: 'AVAILABLE',
      conditionNotes: '',
    };
  }

  get filteredCopies(): any[] {
    return this.copies.filter((copy) => {
      const matchesSearch =
        copy.accessionNumber
          ?.toLowerCase()
          .includes(this.searchText.toLowerCase()) ||
        copy.shelfLocation
          ?.toLowerCase()
          .includes(this.searchText.toLowerCase());

      const matchesStatus =
        this.statusFilter === 'ALL' || copy.copyStatus === this.statusFilter;

      return matchesSearch && matchesStatus;
    });
  }
}

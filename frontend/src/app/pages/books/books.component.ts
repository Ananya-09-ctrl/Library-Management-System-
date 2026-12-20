import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { LibraryApiService } from '../../services/library-api.service';

@Component({
  selector: 'app-books',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './books.component.html',
  styleUrl: './books.component.css'
})
export class BooksComponent implements OnInit {

  showForm = false;
  editingIndex: number | null = null;

  newBook: any = {
    isbn: '',
    title: '',
    authorName: '',
    publisher: '',
    category: '',
    publicationYear: ''
  };

  books: any[] = [];

  constructor(private libraryApi: LibraryApiService) {}

  ngOnInit(): void {
    this.loadBooks();
  }

  loadBooks(): void {
    this.libraryApi.getBooks().subscribe({
      next: (data) => {
        this.books = data;
      },
      error: (error) => {
        console.error('Unable to load books:', error);
        alert('Unable to load books. Please try again.');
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

  addBook(): void {
    const bookData = {
      ...this.newBook,
      publicationYear: Number(this.newBook.publicationYear)
    };

    if (this.editingIndex !== null) {
      const bookId = this.books[this.editingIndex].bookId;

      this.libraryApi.updateBook(bookId, bookData).subscribe({
        next: () => {
          alert('Book updated successfully!');
          this.loadBooks();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to update book.');
        }
      });

    } else {
      this.libraryApi.addBook(bookData).subscribe({
        next: () => {
          alert('Book added successfully!');
          this.loadBooks();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to add book.');
        }
      });
    }
  }

  editBook(index: number): void {
    this.editingIndex = index;
    this.newBook = { ...this.books[index] };
    this.showForm = true;
  }

  deleteBook(index: number): void {
    const book = this.books[index];

    if (confirm('Are you sure you want to delete this book?')) {
      this.libraryApi.deleteBook(book.bookId).subscribe({
        next: () => {
          alert('Book deleted successfully!');
          this.loadBooks();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to delete book.');
        }
      });
    }
  }

  resetForm(): void {
    this.newBook = {
      isbn: '',
      title: '',
      authorName: '',
      publisher: '',
      category: '',
      publicationYear: ''
    };
  }
}
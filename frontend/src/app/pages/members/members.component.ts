import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { LibraryApiService } from '../../services/library-api.service';

@Component({
  selector: 'app-members',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './members.component.html',
  styleUrl: './members.component.css'
})
export class MembersComponent implements OnInit {

  showForm = false;
  editingIndex: number | null = null;
  searchText = '';

  newMember: any = {
    membershipNumber: '',
    fullName: '',
    email: '',
    phone: '',
    joinDate: '',
    memberStatus: 'ACTIVE'
  };

  members: any[] = [];

  constructor(private libraryApi: LibraryApiService) {}

  ngOnInit(): void {
    this.loadMembers();
  }

  loadMembers(): void {
    this.libraryApi.getMembers().subscribe({
      next: (data) => {
        this.members = data;
      },
      error: (error) => {
        console.error('Unable to load members:', error);
        alert('Unable to load members.');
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

  addMember(): void {
    const memberData = { ...this.newMember };

    if (this.editingIndex !== null) {
      const memberId = this.members[this.editingIndex].memberId;

      this.libraryApi.updateMember(memberId, memberData).subscribe({
        next: () => {
          alert('Member updated successfully!');
          this.loadMembers();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to update member.');
        }
      });

    } else {
      this.libraryApi.addMember(memberData).subscribe({
        next: () => {
          alert('Member added successfully!');
          this.loadMembers();
          this.closeForm();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to add member.');
        }
      });
    }
  }

  editMember(index: number): void {
    this.editingIndex = index;
    this.newMember = { ...this.members[index] };
    this.showForm = true;
  }

  deleteMember(index: number): void {
    const member = this.members[index];

    if (confirm('Are you sure you want to delete this member?')) {
      this.libraryApi.deleteMember(member.memberId).subscribe({
        next: () => {
          alert('Member deleted successfully!');
          this.loadMembers();
        },
        error: (error) => {
          console.error(error);
          alert(error.error?.message || 'Unable to delete member.');
        }
      });
    }
  }

  resetForm(): void {
    this.newMember = {
      membershipNumber: '',
      fullName: '',
      email: '',
      phone: '',
      joinDate: '',
      memberStatus: 'ACTIVE'
    };
  }

  get filteredMembers(): any[] {
    return this.members.filter(member =>
      member.fullName?.toLowerCase().includes(this.searchText.toLowerCase()) ||
      member.membershipNumber?.toLowerCase().includes(this.searchText.toLowerCase())
    );
  }
}
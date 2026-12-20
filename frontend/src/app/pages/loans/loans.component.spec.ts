/// <reference types="jasmine" />
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { LoansComponent } from './loans.component';
import { LibraryApiService } from '../../services/library-api.service';
import { of } from 'rxjs';

describe('LoansComponent', () => {
  let component: LoansComponent;
  let fixture: ComponentFixture<LoansComponent>;

  const mockLibraryApi = {
    getLoans: () => of([])
  };

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LoansComponent],
      providers: [
        {
          provide: LibraryApiService,
          useValue: mockLibraryApi
        }
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(LoansComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
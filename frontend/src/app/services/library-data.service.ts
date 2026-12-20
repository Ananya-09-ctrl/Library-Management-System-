import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class LibraryDataService {

  public books: any[] = [];
  public members: any[] = [];
  public copies: any[] = [];
  public loans: any[] = [];
  public reservations: any[] = [];

  constructor() {}

}
import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Header } from '../header/header';

@Component({
  selector: 'app-main-layout',
  imports: [Header, RouterOutlet],
  template: `
    <app-header />
    <main class="container">
      <router-outlet />
    </main>
  `,
})
export class MainLayout {}
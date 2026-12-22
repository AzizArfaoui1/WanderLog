import { Component, inject, signal } from '@angular/core';
import { NavigationEnd, Router, RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { filter } from 'rxjs';

@Component({
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  private readonly router = inject(Router);
  readonly primaryLinks = [
    { label: 'Tableau de bord', path: '/dashboard', icon: '⌂' },
    { label: 'Voyages', path: '/trips', icon: '↗' },
    { label: 'Lieux', path: '/places', icon: '⌖' },
    { label: 'Villes', path: '/cities', icon: '▦' },
    { label: 'Pays', path: '/countries', icon: '◎' },
    { label: 'Visites', path: '/visits', icon: '◷' },
  ];
  readonly secondaryLinks = [
    { label: 'Utilisateurs', path: '/users', icon: '♙' },
    { label: 'Lieux enregistrés', path: '/saved-places', icon: '♡' },
    { label: 'Membres de voyage', path: '/trip-members', icon: '♧' },
    { label: 'Étapes de voyage', path: '/trip-stops', icon: '☷' },
    { label: 'Traductions', path: '/place-translations', icon: '文' },
    { label: 'Médias', path: '/visit-medias', icon: '▧' },
  ];
  readonly pageTitle = signal('Tableau de bord');
  constructor() {
    this.router.events.pipe(filter((event) => event instanceof NavigationEnd)).subscribe(() => {
      const url = this.router.url.split('?')[0].split('#')[0];
      this.pageTitle.set([...this.primaryLinks, ...this.secondaryLinks].find((item) => url === item.path || url.startsWith(`${item.path}/`))?.label ?? 'Tableau de bord');
    });
  }
}

import { Routes } from '@angular/router';
import { PagePlaceholderComponent } from './shared/page-placeholder.component';
import { SplashComponent } from './features/splash/splash.component';

export const routes: Routes = [
  { path: '', pathMatch: 'full', component: SplashComponent },
  { path: 'login', component: PagePlaceholderComponent, data: { title: 'Connexion' } },
  { path: 'register', component: PagePlaceholderComponent, data: { title: 'Créer un compte' } },
  { path: 'dashboard', component: PagePlaceholderComponent, data: { title: 'Tableau de bord' } },
  { path: 'trips', component: PagePlaceholderComponent, data: { title: 'Voyages' } },
  { path: 'places', component: PagePlaceholderComponent, data: { title: 'Lieux' } },
  { path: 'cities', component: PagePlaceholderComponent, data: { title: 'Villes' } },
  { path: 'countries', component: PagePlaceholderComponent, data: { title: 'Pays' } },
  { path: 'visits', component: PagePlaceholderComponent, data: { title: 'Visites' } },
  { path: 'users', component: PagePlaceholderComponent, data: { title: 'Utilisateurs' } },
  { path: 'saved-places', component: PagePlaceholderComponent, data: { title: 'Lieux enregistrés' } },
  { path: 'trip-members', component: PagePlaceholderComponent, data: { title: 'Membres de voyage' } },
  { path: 'trip-stops', component: PagePlaceholderComponent, data: { title: 'Étapes de voyage' } },
  { path: 'place-translations', component: PagePlaceholderComponent, data: { title: 'Traductions' } },
  { path: 'visit-medias', component: PagePlaceholderComponent, data: { title: 'Médias' } },
  { path: '**', redirectTo: 'dashboard' },
];

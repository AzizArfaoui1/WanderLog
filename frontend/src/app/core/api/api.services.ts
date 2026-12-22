import { Injectable } from '@angular/core';
import { CrudApiService } from './crud-api.service';
import { City, CityRequest, Country, CountryRequest, Place, PlaceRequest, PlaceTranslation, PlaceTranslationRequest, SavedPlace, SavedPlaceRequest, Trip, TripMember, TripMemberRequest, TripRequest, TripStop, TripStopRequest, User, UserRequest, Visit, VisitMedia, VisitMediaRequest, VisitRequest } from './api.models';

@Injectable({ providedIn: 'root' }) export class UsersApi extends CrudApiService<User, UserRequest> { protected readonly endpoint = 'users'; }
@Injectable({ providedIn: 'root' }) export class CountriesApi extends CrudApiService<Country, CountryRequest> { protected readonly endpoint = 'countries'; }
@Injectable({ providedIn: 'root' }) export class CitiesApi extends CrudApiService<City, CityRequest> { protected readonly endpoint = 'cities'; }
@Injectable({ providedIn: 'root' }) export class PlacesApi extends CrudApiService<Place, PlaceRequest> { protected readonly endpoint = 'places'; }
@Injectable({ providedIn: 'root' }) export class PlaceTranslationsApi extends CrudApiService<PlaceTranslation, PlaceTranslationRequest> { protected readonly endpoint = 'place-translations'; }
@Injectable({ providedIn: 'root' }) export class TripsApi extends CrudApiService<Trip, TripRequest> { protected readonly endpoint = 'trips'; }
@Injectable({ providedIn: 'root' }) export class TripMembersApi extends CrudApiService<TripMember, TripMemberRequest> { protected readonly endpoint = 'trip-members'; }
@Injectable({ providedIn: 'root' }) export class TripStopsApi extends CrudApiService<TripStop, TripStopRequest> { protected readonly endpoint = 'trip-stops'; }
@Injectable({ providedIn: 'root' }) export class SavedPlacesApi extends CrudApiService<SavedPlace, SavedPlaceRequest> { protected readonly endpoint = 'saved-places'; }
@Injectable({ providedIn: 'root' }) export class VisitsApi extends CrudApiService<Visit, VisitRequest> { protected readonly endpoint = 'visits'; }
@Injectable({ providedIn: 'root' }) export class VisitMediasApi extends CrudApiService<VisitMedia, VisitMediaRequest> { protected readonly endpoint = 'visit-medias'; }

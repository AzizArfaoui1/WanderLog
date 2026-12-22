export enum Continent { AFRICA = 'AFRICA', ASIA = 'ASIA', EUROPE = 'EUROPE', NORTH_AMERICA = 'NORTH_AMERICA', SOUTH_AMERICA = 'SOUTH_AMERICA', OCEANIA = 'OCEANIA', ANTARTICA = 'ANTARTICA' }
export enum ModerationStatus { VISIBLE = 'VISIBLE', PENDING = 'PENDING', HIDDEN = 'HIDDEN', REMOVED = 'REMOVED' }
export enum PlaceCategory { HISTORICAL_SITE = 'HISTORICAL_SITE', MONUMENT = 'MONUMENT', MUSEUM = 'MUSEUM', RELIGIOUS_SITE = 'RELIGIOUS_SITE', TOURIST_ATTRACTION = 'TOURIST_ATTRACTION', NATURE = 'NATURE', BEACH = 'BEACH', HIDDEN_GEM = 'HIDDEN_GEM', FOOD_DRINK = 'FOOD_DRINK', NIGHTLIFE = 'NIGHTLIFE', ACTIVITY = 'ACTIVITY', ACCOMMODATION = 'ACCOMMODATION', TRANSPORT = 'TRANSPORT', OTHER = 'OTHER' }
export enum TravelStyle { BACKPACKER = 'BACKPACKER', COMFORT = 'COMFORT', LUXURY = 'LUXURY', FAMILY = 'FAMILY', SOLO = 'SOLO', COUPLE = 'COUPLE', ADVENTURE = 'ADVENTURE', CULTURE = 'CULTURE', ROAD_TRIP = 'ROAD_TRIP' }
export enum TripRole { OWNER = 'OWNER', EDITOR = 'EDITOR', VIEWER = 'VIEWER' }
export enum TimeSource { DECLARED = 'DECLARED', CHECKIN_CHECKOUT = 'CHECKIN_CHECKOUT', GPS_AUTO = 'GPS_AUTO' }
export enum Verification { NONE = 'NONE', PHOTO_EXIF = 'PHOTO_EXIF', GPS_CHECKIN = 'GPS_CHECKIN' }
export enum Visibility { PUBLIC = 'PUBLIC', PRIVATE = 'PRIVATE', INVITE_ONLY = 'INVITE_ONLY', FOLLOWERS = 'FOLLOWERS' }

export interface CountryRequest { iso2: string; name: string; continent: Continent }
export interface Country extends CountryRequest { id: number }
export interface CityRequest { name: string; latitude: number | null; longitude: number | null; countryId: number }
export interface City extends CityRequest { id: number }
export interface PlaceRequest { name: string; latitude: number | null; longitude: number | null; category: PlaceCategory; isVerified: boolean; status: ModerationStatus; cityId: number; countryId: number }
export interface Place extends PlaceRequest { id: number }
export interface PlaceTranslationRequest { locale: string; name: string; description: string; placeId: number }
export interface PlaceTranslation extends PlaceTranslationRequest { id: number }
export interface UserRequest { username: string; email: string; bio: string; locale: string; homeCountryId: number | null; isPrivate: boolean; travelStyles: TravelStyle[] }
export interface User extends Omit<UserRequest, 'homeCountryId'> { id: number; role: string; createdAt: string; updatedAt: string; deletedAt: string | null; emailVerified: boolean; homeCountry: Country | null }
export interface TripRequest { title: string; visibility: Visibility; userId: number }
export interface Trip extends TripRequest { id: number }
export interface TripMemberRequest { role: TripRole; tripId: number; userId: number }
export interface TripMember extends TripMemberRequest { id: number }
export interface TripStopRequest { dayIndex: number; position: number; plannedMinutes: number; placeId: number; tripId: number }
export interface TripStop extends TripStopRequest { id: number }
export interface SavedPlaceRequest { note: string; userId: number; placeId: number }
export interface SavedPlace extends SavedPlaceRequest { id: number }
export interface VisitRequest { visitedOn: string; timeSpentMinutes: number; timeSource: TimeSource; rating: number; travelStyle: TravelStyle; verification: Verification; visibility: Visibility; status: ModerationStatus; userId: number; tripId: number | null; placeId: number }
export interface Visit extends VisitRequest { id: number }
export interface VisitMediaRequest { storagePath: string; blurhash: string; takenAt: string | null; visitId: number }
export interface VisitMedia extends VisitMediaRequest { id: number }
export interface PlaceStats { visitCount: number; medianMinutes: number; bayesRating: number }

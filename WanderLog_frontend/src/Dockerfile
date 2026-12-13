FROM node:20-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
RUN npm run build -- --configuration production
FROM nginx:alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
# Vérifier le chemin exact généré par votre version d'Angular
COPY --from=build /app/dist/<nom-projet>/browser /usr/share/nginx/html
EXPOSE 80
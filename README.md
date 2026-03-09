# Fight Club - Microservices Architecture

Kompletan Fight Club microservices sistem sa Spring Cloud i Docker podrškkom.

## Arhitektura

### Činioci sistema:

1. **Fighter Service (port 8001)** - Upravljanje borcima
2. **Fight Service (port 8002)** - Upravljanje mečevima sa probabilističkim proračunom
3. **Tournament Service (port 8003)** - Upravljanje turnirima
4. **Statistics Service (port 8004)** - Rangiranje i statistika
5. **Eureka Server (port 8761)** - Service Discovery
6. **Config Server (port 8888)** - Centralizovana konfiguracija
7. **API Gateway (port 8765)** - Gateway sa JWT autentifikacijom
8. **MySQL (port 3306)** - Baza podataka

## Prerequisiti

- Java 21+
- Maven 3.8+
- Docker & Docker Compose
- MySQL 8.0+ (ako koristiš lokalni setup)
- Git

## Lokalni Setup (bez Docker-a)

### 1. Pripremi bazu

```bash
mysql -u root -p < database.sql
```

### 2. Build projekat

```bash
mvn clean install
```

### 3. Pokreni servise redom:

```bash
# Eureka Server (obavezno prvo)
cd eureka-server
mvn spring-boot:run

# Config Server (u novom terminalu)
cd config-server
mvn spring-boot:run

# Fighter Service (u novom terminalu)
cd fighter-service
mvn spring-boot:run

# Fight Service (u novom terminalu)
cd fight-service
mvn spring-boot:run

# Tournament Service (u novom terminalu)
cd tournament-service
mvn spring-boot:run

# Statistics Service (u novom terminalu)
cd statistics-service
mvn spring-boot:run

# API Gateway (u novom terminalu)
cd api-gateway
mvn spring-boot:run
```

## Docker Setup

### Build sve slike

```bash
docker-compose build
```

### Pokreni sve servise

```bash
docker-compose up
```

### Zaustavi sve servise

```bash
docker-compose down
```

### Vidi logove

```bash
docker-compose logs -f
```

## API Endpoints

### 1. Autentifikacija (API Gateway)

**Login:**
```bash
POST http://localhost:8765/api/auth/login
Content-Type: application/json

{
  "username": "fighter1"
}
```

Odgovor:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "username": "fighter1",
  "type": "Bearer"
}
```

**Validacija tokena:**
```bash
POST http://localhost:8765/api/auth/validate
Content-Type: application/json

{
  "token": "eyJhbGciOiJIUzUxMiJ9..."
}
```

### 2. Fighter Service (8001)

**Kreiraj borca:**
```bash
POST http://localhost:8765/api/fighters
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "Novak Đoković",
  "weightClass": "Heavy",
  "birthDate": "1987-05-22",
  "nationality": "Serbia",
  "experienceYears": 15,
  "skillLevel": 9
}
```

**Dobij borca:**
```bash
GET http://localhost:8765/api/fighters/{id}
Authorization: Bearer <token>
```

**Dobij sve borce:**
```bash
GET http://localhost:8765/api/fighters
Authorization: Bearer <token>
```

**Dobij najbolje borce:**
```bash
GET http://localhost:8765/api/fighters/top-fighters?limit=10
Authorization: Bearer <token>
```

**Ažuriraj borca:**
```bash
PUT http://localhost:8765/api/fighters/{id}
Authorization: Bearer <token>
Content-Type: application/json
```

**Ažuriraj pobede/poraze:**
```bash
PATCH http://localhost:8765/api/fighters/{id}/record?result=WIN
Authorization: Bearer <token>
```

**Obriši borca:**
```bash
DELETE http://localhost:8765/api/fighters/{id}
Authorization: Bearer <token>
```

### 3. Fight Service (8002)

**Rasporedi mečko:**
```bash
POST http://localhost:8765/api/fights/schedule?fighter1Id=1&fighter2Id=2&fightType=EXHIBITION
Authorization: Bearer <token>
```

**Dobij mečko:**
```bash
GET http://localhost:8765/api/fights/{id}
Authorization: Bearer <token>
```

**Dobij sve mečkove:**
```bash
GET http://localhost:8765/api/fights
Authorization: Bearer <token>
```

**Simuliraj mečko (kompleksna operacija sa probabilističkim proračunom):**
```bash
POST http://localhost:8765/api/fights/{id}/simulate
Authorization: Bearer <token>
```

**Dobij istoriju mečka:**
```bash
GET http://localhost:8765/api/fights/{id}/history
Authorization: Bearer <token>
```

### 4. Tournament Service (8003)

**Kreiraj turnir:**
```bash
POST http://localhost:8765/api/tournaments
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "European Championship 2026",
  "description": "Championship tournament",
  "startDate": "2026-04-01",
  "endDate": "2026-04-10",
  "tournamentType": "KNOCKOUT",
  "maxParticipants": 16
}
```

**Dobij turnir:**
```bash
GET http://localhost:8765/api/tournaments/{id}
Authorization: Bearer <token>
```

**Dodaj učesnika:**
```bash
POST http://localhost:8765/api/tournaments/{tournamentId}/participants/{fighterId}
Authorization: Bearer <token>
```

**Generiši bracket:**
```bash
POST http://localhost:8765/api/tournaments/{tournamentId}/generate-bracket
Authorization: Bearer <token>
```

**Dobij bracket:**
```bash
GET http://localhost:8765/api/tournaments/{tournamentId}/bracket
Authorization: Bearer <token>
```

### 5. Statistics Service (8004)

**Dobij ranking:**
```bash
GET http://localhost:8765/api/statistics/rankings/{fighterId}
Authorization: Bearer <token>
```

**Dobij top 10 boraca:**
```bash
GET http://localhost:8765/api/statistics/rankings/top/10
Authorization: Bearer <token>
```

**Dobij leaderboard:**
```bash
GET http://localhost:8765/api/statistics/leaderboard
Authorization: Bearer <token>
```

**Ažuriraj season statistics:**
```bash
POST http://localhost:8765/api/statistics/season/{fighterId}?result=WIN
Authorization: Bearer <token>
```

## Database Schema

Baza ima sledeće tabele:

### Fighter Service
- `fighter` - Osnovni podaci o borcima
- `fighter_stats` - Statistika po borcu
- `fighter_achievements` - Dostignuća borca

### Fight Service
- `fight` - Podaci o mečevima
- `fight_history` - Istorija događaja tokom mečka
- `fight_rules` - Pravila mečka

### Tournament Service
- `tournament` - Informacije o turnirima
- `tournament_participant` - Učesnici turnira
- `tournament_bracket` - Bracket struktura

### Statistics Service
- `fighter_ranking` - Rang boraca
- `leaderboard` - Leaderboard
- `season_statistics` - Sezonska statistika

## Kompleksne Operacije

### 1. Probabilistički Proračun Šansi (Fight Service)

Fight Service koristi složenu formulu za izračunavanje šansi pobede:

```
Osnovna šansa = nivo veštine (0-10)
+ Bonus za iskustvo = (godine iskustva * 0.1), max 2
+ Win ratio = (ukupne pobede / ukupne meceve) * 2

Finalna šansa = (Igrač A šansa) / (Igrač A šansa + Igrač B šansa) * 100%
```

Kada simuliraš mečko, rezultat se generiše na osnovu ovih šansi.

### 2. Rangiranje Boraca (Statistics Service)

Rang se izračunava na osnovu:
- Broja pobeda (10 poena po pobedi)
- Nivoa veštine (5 poena po nivou)
- Iskustva (2 boda po godini)

### 3. Turniri (Tournament Service)

Sistem generiše knockout turnire sa automatskim bracket generisanjem.

## Testing

### Koristi Postman ili slično za testiranje

1. Importuj sve endpoint-e
2. Prvo login preko `/api/auth/login`
3. Kopiraj token
4. Stavi token u `Authorization: Bearer <token>` header
5. Testiraj sve endpoint-e

## Key Features

### Microservices
✅ 4 domen-specifična servisa (Fighter, Fight, Tournament, Statistics)
✅ Svaki servis ima sopstvenu bazu (ili sopstvene tabele)
✅ Kompleksna poslovna logika (probabilistički proračun, turnir generisanje)

### Service Communication
✅ Feign za sinhnu komunikaciju između servisa
✅ Kompleksne operacije koje pozivaju druge servise

### API Gateway
✅ Centralgledanje za sve servise
✅ JWT autentifikacija i autorizacija
✅ Request routing

### Configuration
✅ Centralizovana konfiguracija via Config Server
✅ Properties iz Git repozitorijuma

### Service Discovery
✅ Eureka za registraciju i discovery servisa
✅ Automatski load balancing

### Error Handling
✅ Globalni exception handlers u svakom servisu
✅ Validacija ulaza sa Jakarta Validation
✅ Informativni error odgovori

### Docker
✅ Dockerfile za svaki servis
✅ docker-compose za lak startup
✅ MySQL u Dockeru

## Struktura Foldera

```
Fight_club_rzk/
├── fighter-service/
├── fight-service/
├── tournament-service/
├── statistics-service/
├── eureka-server/
├── config-server/
├── api-gateway/
├── config-repo/          (Git repo za Config Server)
├── database.sql          (Database schema)
├── docker-compose.yml
└── README.md
```

## Napomene za Prebenu

1. **Build proces**: Pre pokretanja, uradi `mvn clean install`
2. **Database**: Prvo kreiraj fight_club bazu
3. **Redosled pokretanja**: Eureka → Config Server → ostali servisi
4. **JWT Token**: Koristiš bilo koji username, API će generisati token
5. **Localhost vs Docker**: Ako koristiš Docker, koristi docker hostnames (eureka-server, mysql, itd.)

## Kontakt/Napomene

Sistem je kompletan i gotov za deployment. Sve kompleksne operacije su implementirane kako je traženo u specifikaciji za projekat.

# Fight Club - Microservices Architecture

Complete Fight Club microservices system with Spring Cloud and Docker support.

## Architecture

### System Components:

1. **Fighter Service (port 8001)** - Fighter management
2. **Fight Service (port 8002)** - Fight management with probabilistic calculation
3. **Tournament Service (port 8003)** - Tournament management
4. **Statistics Service (port 8004)** - Ranking and statistics
5. **Eureka Server (port 8761)** - Service Discovery
6. **Config Server (port 8888)** - Centralized configuration
7. **API Gateway (port 8765)** - Gateway with JWT authentication
8. **MySQL (port 3306)** - Database

## Prerequisites

- Java 21+
- Maven 3.8+
- Docker & Docker Compose
- MySQL 8.0+ (if using local setup)
- Git

## Local Setup (without Docker)

### 1. Prepare database

```bash
mysql -u root -p < database.sql
```

### 2. Build project

```bash
mvn clean install
```

### 3. Start services in order:

```bash
# Eureka Server (mandatory first)
cd eureka-server
mvn spring-boot:run

# Config Server (in new terminal)
cd config-server
mvn spring-boot:run

# Fighter Service (in new terminal)
cd fighter-service
mvn spring-boot:run

# Fight Service (in new terminal)
cd fight-service
mvn spring-boot:run

# Tournament Service (in new terminal)
cd tournament-service
mvn spring-boot:run

# Statistics Service (in new terminal)
cd statistics-service
mvn spring-boot:run

# API Gateway (in new terminal)
cd api-gateway
mvn spring-boot:run
```

## Docker Setup

### Build all images

```bash
docker-compose build
```

### Start all services

```bash
docker-compose up
```

### Stop all services

```bash
docker-compose down
```

### View logs

```bash
docker-compose logs -f
```

## API Endpoints

### 1. Authentication (API Gateway)

**Login:**
```bash
POST http://localhost:8765/api/auth/login
Content-Type: application/json

{
  "username": "fighter1"
}
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9...",
  "username": "fighter1",
  "type": "Bearer"
}
```

**Token validation:**
```bash
POST http://localhost:8765/api/auth/validate
Content-Type: application/json

{
  "token": "eyJhbGciOiJIUzUxMiJ9..."
}
```

### 2. Fighter Service (8001)

**Create fighter:**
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

**Get fighter:**
```bash
GET http://localhost:8765/api/fighters/{id}
Authorization: Bearer <token>
```

**Get all fighters:**
```bash
GET http://localhost:8765/api/fighters
Authorization: Bearer <token>
```

**Get top fighters:**
```bash
GET http://localhost:8765/api/fighters/top-fighters?limit=10
Authorization: Bearer <token>
```

**Update fighter:**
```bash
PUT http://localhost:8765/api/fighters/{id}
Authorization: Bearer <token>
Content-Type: application/json
```

**Update wins/losses:**
```bash
PATCH http://localhost:8765/api/fighters/{id}/record?result=WIN
Authorization: Bearer <token>
```

**Delete fighter:**
```bash
DELETE http://localhost:8765/api/fighters/{id}
Authorization: Bearer <token>
```

### 3. Fight Service (8002)

**Schedule fight:**
```bash
POST http://localhost:8765/api/fights/schedule?fighter1Id=1&fighter2Id=2&fightType=EXHIBITION
Authorization: Bearer <token>
```

**Get fight:**
```bash
GET http://localhost:8765/api/fights/{id}
Authorization: Bearer <token>
```

**Get all fights:**
```bash
GET http://localhost:8765/api/fights
Authorization: Bearer <token>
```

**Simulate fight (complex operation with probabilistic calculation):**
```bash
POST http://localhost:8765/api/fights/{id}/simulate
Authorization: Bearer <token>
```

**Get fight history:**
```bash
GET http://localhost:8765/api/fights/{id}/history
Authorization: Bearer <token>
```

### 4. Tournament Service (8003)

**Create tournament:**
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

**Get tournament:**
```bash
GET http://localhost:8765/api/tournaments/{id}
Authorization: Bearer <token>
```

**Add participant:**
```bash
POST http://localhost:8765/api/tournaments/{tournamentId}/participants/{fighterId}
Authorization: Bearer <token>
```

**Generate bracket:**
```bash
POST http://localhost:8765/api/tournaments/{tournamentId}/generate-bracket
Authorization: Bearer <token>
```

**Get bracket:**
```bash
GET http://localhost:8765/api/tournaments/{tournamentId}/bracket
Authorization: Bearer <token>
```

### 5. Statistics Service (8004)

**Get ranking:**
```bash
GET http://localhost:8765/api/statistics/rankings/{fighterId}
Authorization: Bearer <token>
```

**Get top 10 fighters:**
```bash
GET http://localhost:8765/api/statistics/rankings/top/10
Authorization: Bearer <token>
```

**Get leaderboard:**
```bash
GET http://localhost:8765/api/statistics/leaderboard
Authorization: Bearer <token>
```

**Update season statistics:**
```bash
POST http://localhost:8765/api/statistics/season/{fighterId}?result=WIN
Authorization: Bearer <token>
```

## Database Schema

The database contains the following tables:

### Fighter Service
- `fighter` - Basic fighter information
- `fighter_stats` - Statistics per fighter
- `fighter_achievements` - Fighter achievements

### Fight Service
- `fight` - Fight data
- `fight_history` - Fight event history
- `fight_rules` - Fight rules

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

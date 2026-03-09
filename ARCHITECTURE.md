# ARHITEKTURA SISTEMA

Detaljni pregled Fight Club microservices arhitekture.

## 1. Sistemska Arhitektura

```
┌─────────────────────────────────────────────────────────────────┐
│                        API GATEWAY (8765)                       │
│  Spring Cloud Gateway + JWT Authentication                      │
│  - Token validation                                             │
│  - Request routing via Eureka Discovery                         │
│  - Load balancing                                               │
└───────┬──────────┬──────────┬──────────┬────────────────────────┘
        │          │          │          │
        ├────┬─────┴─┬────┬───┴──┬────┬──┴──┬────┐
        │    │       │    │      │    │     │    │
   ┌────▼─┐┌─▼─┐┌────▼──┐┌▼───┐   │    │     │    │
   │ Auth ││   ││       ││    │  │    │     │    │
   └──────┘└───┘└───────┘└────┘  │    │     │    │
                                 │    │     │    │
┌────────────────────────────────┼────┼─────┼────┼────────────────┐
│              SERVICE DISCOVERY (Eureka 8761)                    │
│  - Fighter Service (8001) - REGISTERED                          │
│  - Fight Service (8002) - REGISTERED                            │
│  - Tournament Service (8003) - REGISTERED                       │
│  - Statistics Service (8004) - REGISTERED                       │
└─────────────────────────────────────────────────────────────────┘
        │                    │                    │
        ▼                    ▼                    ▼
┌──────────────┐    ┌───────────────┐    ┌───────────────┐
│ CONFIG       │    │ STATISTICS    │    │ TOURNAMENT    │
│ SERVER (8888)│    │ SERVICE (8004)│    │ SERVICE (8003)│
│              │    │ - Ranking Cal │    │ - Bracket Gen │
│ Git Backed   │    │ - Leaderboard │    │ - Participant │
│ Config       │    │ - Season Stats│    │ Mgmt          │
└──────────────┘    └───────────────┘    └───────────────┘
        │                    │                    │
        │         ┌──────────┼────────────────┐   │
        │         │          │                │   │
        ▼         ▼          ▼                ▼   ▼
┌──────────────────────────────────────────────────────────┐
│                      DATABASE (MySQL 8.0)                │
│  ┌─────────────┐  ┌──────────────┐  ┌──────────────┐     │
│  │ Fighter     │  │ Fight        │  │ Tournament   │     │
│  │ Tables      │  │ Tables       │  │ Tables       │     │
│  └─────────────┘  └──────────────┘  └──────────────┘     │
│  11 Tables Total - 1 Database, Service-Specific Schema   │
└──────────────────────────────────────────────────────────┘
```

## 2. Microservices

### Fighter Service (Port 8001)
**Odgovornost:**
- Upravljanje borcima
- Čuvanje statistike po borcu
- Filtiranje i pretraga boraca

**Database Tables:**
- `fighter` (glavna tabela)
- `fighter_stats` (statistika)
- `fighter_achievements` (dostignuća)

**Ključne Operacije:**
```
POST   /api/fighters                    → Kreiraj borca
GET    /api/fighters                    → Svi borci
GET    /api/fighters/{id}               → Jedan borač
GET    /api/fighters/top-fighters       → Najbolji borci
PATCH  /api/fighters/{id}/record        → Ažuriraj pobede/poraze
DELETE /api/fighters/{id}               → Obriši
```

**Interservices:**
- Koristi se od: Fight, Tournament, Statistics servisa

---

### Fight Service (Port 8002)
**Odgovornost:**
- Upravljanje mečevima
- PROBABILISTIČKI PRORAČUN šansi
- Simulacija mečeva

**Database Tables:**
- `fight` (mečevi)
- `fight_history` (istorija događaja)
- `fight_rules` (pravila)

**Kompleksna Logika - Probabilistički Proračun:**
```
Input: Fighter1 (skill=8, experience=10, wins=5, losses=2)
       Fighter2 (skill=7, experience=8, wins=3, losses=1)

Korak 1: Osnovna šansa
   Fighter1_base = 8 (0-10 skill level)
   Fighter2_base = 7

Korak 2: Bonus za iskustvo
   Fighter1_exp = min(10 * 0.1, 2.0) = 1.0
   Fighter2_exp = min(8 * 0.1, 2.0) = 0.8

Korak 3: Win Ratio bonus
   Fighter1_wins = (5 / 7) * 2.0 = 1.43
   Fighter2_wins = (3 / 4) * 2.0 = 1.5

Korak 4: Ukupna šansa
   Fighter1_total = 8 + 1.0 + 1.43 = 10.43
   Fighter2_total = 7 + 0.8 + 1.5 = 9.3

Korak 5: Verovatnoća
   Fighter1_probability = 10.43 / (10.43 + 9.3) * 100 = 52.83%
   Fighter2_probability = 9.3 / (10.43 + 9.3) * 100 = 47.17%

Simulacija: random(0-100) vs Fighter1_probability
   Ako je 45.2 < 52.83 → Fighter1 WINS
   Rezultat: random(KO/SUBMISSION/DECISION)
```

**Ključne Operacije:**
```
POST /api/fights/schedule        → Rasporedi sa probabilističkim proračunom
GET  /api/fights/{id}            → Dobij mečko
POST /api/fights/{id}/simulate   → SIMULIRAJ sa random rezultatom
GET  /api/fights/{id}/history    → Istorija mečka
```

**Interservices:**
- Poziva: Fighter Service (Feign)
- Koristi se od: Tournament, Statistics servisa

---

### Tournament Service (Port 8003)
**Odgovornost:**
- Upravljanje turnirima
- Kreiranje turnira
- Generisanje KNOCKOUT bracket-a

**Database Tables:**
- `tournament` (informacije o turniru)
- `tournament_participant` (učesnici sa seed brojevima)
- `tournament_bracket` (struktura mečeva)

**Kompleksna Logika - Bracket Generation:**
```
Input: Tournament sa 8 učesnika
   Participants: [Fighter1, Fighter2, Fighter3, Fighter4, 
                  Fighter5, Fighter6, Fighter7, Fighter8]

Round 1 - 8 → 4 (4 mečka)
   Match 1: Fighter1 vs Fighter2
   Match 2: Fighter3 vs Fighter4
   Match 3: Fighter5 vs Fighter6
   Match 4: Fighter7 vs Fighter8

Round 2 - 4 → 2 (2 mečka)
   Match 1: Winner(Match1) vs Winner(Match2)
   Match 2: Winner(Match3) vs Winner(Match4)

Round 3 - 2 → 1 (1 mečko)
   Match 1: Winner(Match1) vs Winner(Match2) [FINALE]

Algoritam:
1. Sortira učesnike po seeding broju
2. Generiše parove (0-1, 2-3, itd)
3. Kreira TournamentBracket za svaki par
4. Postavlja RoundNumber = 1, MatchNumber = index/2 + 1
```

**Ključne Operacije:**
```
POST /api/tournaments                          → Kreiraj turnir
POST /api/tournaments/{id}/participants/{fid}  → Dodaj učesnika
POST /api/tournaments/{id}/generate-bracket    → Generiši KNOCKOUT bracket
GET  /api/tournaments/{id}/bracket             → Dobij bracket
```

**Interservices:**
- Poziva: Fight Service (Feign za mečeve)

---

### Statistics Service (Port 8004)
**Odgovornost:**
- Rangiranje boraca
- Leaderboard po težinskoj kategoriji
- Sezonska statistika

**Database Tables:**
- `fighter_ranking` (rang i rating poeni)
- `leaderboard` (leaderboard pozicije)
- `season_statistics` (sezonske statistike)

**Kompleksna Logika - Rating Calculation:**
```
Input: Fighter sa sledećim podacima:
   - Total Wins: 12
   - Total Losses: 2
   - Skill Level: 8
   - Experience Years: 5

Korak 1: Total Fights
   totalFights = 12 + 2 = 14

Korak 2: Win Percentage
   winPercentage = (12 / 14) * 100 = 85.71%

Korak 3: Rating Points
   ratingPoints = (wins × 10) + (skillLevel × 5) + (experienceYears × 2)
   ratingPoints = (12 × 10) + (8 × 5) + (5 × 2)
   ratingPoints = 120 + 40 + 10 = 170

Korak 4: Ranking
   Sortira sve borce po ratingPoints (descending)
   Dodeluje rank: 1, 2, 3, ... N

Rezultat:
   {
     rank: 3,
     fighterName: "John Doe",
     ratingPoints: 170,
     totalFights: 14,
     wins: 12,
     losses: 2,
     winPercentage: 85.71
   }
```

**Ključne Operacije:**
```
GET /api/statistics/rankings                        → Svi ranking-i
GET /api/statistics/rankings/{fighterId}            → Rang borca
GET /api/statistics/rankings/top/10                 → Top 10
GET /api/statistics/leaderboard                     → Leaderboard
GET /api/statistics/leaderboard/by-weight-class    → Po kategoriji
POST /api/statistics/season/{fighterId}            → Season stats
POST /api/statistics/recalculate-rankings          → Recalculate
```

**Interservices:**
- Poziva: Fighter Service (prikupljanje podataka)

---

### API Gateway (Port 8765)
**Odgovornost:**
- Centralna ulazna tačka
- JWT autentifikacija
- Routing na servise
- Load balancing

**JWT Validacija:**
```
Token Format: Bearer <JWT_TOKEN>

JWT Structure:
   Header: {alg: "HS512"}
   Payload: {sub: "username", iat: timestamp, exp: timestamp}
   Signature: HMAC-SHA256(secret)

Token Lifespan: 3600 sekundi (1 sat)

Validacija:
1. Proveriti format "Bearer ..."
2. Ekstraktovati token
3. Proveriti signature sa tajnom
4. Proveriti expiration
5. Ako validan → dodaj X-User-Id header
6. Ako nevalidan → 401 Unauthorized
```

**Rute:**
```
/api/fighters/**      → lb://fighter-service (8001)
/api/fights/**        → lb://fight-service (8002)
/api/tournaments/**   → lb://tournament-service (8003)
/api/statistics/**    → lb://statistics-service (8004)
/api/auth/**          → Gateway Auth Controller
```

---

### Config Server (Port 8888)
**Odgovornost:**
- Centralizovana konfiguracija
- Verzionisanje svojstava
- Git backend

**Property Fajlovi:**
```
fighter-service.properties
   - Database URL
   - Eureka registracija
   - JPA konfiguracija

fight-service.properties
   - Database URL
   - Eureka registracija
   - Feign timeout (5000ms)

tournament-service.properties
   - Database URL
   - Eureka registracija
   - Feign timeout (5000ms)

statistics-service.properties
   - Database URL
   - Eureka registracija
   - Feign timeout (5000ms)
```

---

### Eureka Server (Port 8761)
**Odgovornost:**
- Service Discovery
- Registry održavanje
- Health checks

**Registrovani Servisi:**
- fighter-service (8001)
- fight-service (8002)
- tournament-service (8003)
- statistics-service (8004)
- api-gateway (8765)

---

## 3. Baza Podataka

### Schema Overview

#### Fighter Service Tables
```sql
-- Osnovni podaci o borcima
CREATE TABLE fighter (
  id BIGINT PRIMARY KEY,
  name VARCHAR(100) NOT NULL UNIQUE,
  weight_class VARCHAR(40),
  birth_date DATE,
  nationality VARCHAR(50),
  experience_years INT,
  skill_level INT (0-10),
  total_wins INT,
  total_losses INT,
  total_draws INT,
  status ENUM('ACTIVE', 'INACTIVE', 'RETIRED')
);

-- Statistika po borcu
CREATE TABLE fighter_stats (
  id BIGINT PRIMARY KEY,
  fighter_id BIGINT FOREIGN KEY,
  knockout_ratio FLOAT,
  win_ratio FLOAT,
  submission_wins INT,
  knockout_wins INT,
  decision_wins INT
);

-- Dostignuća
CREATE TABLE fighter_achievements (
  id BIGINT PRIMARY KEY,
  fighter_id BIGINT FOREIGN KEY,
  achievement_name VARCHAR(200),
  achieved_date TIMESTAMP
);
```

#### Fight Service Tables
```sql
-- Informacije o mečevima
CREATE TABLE fight (
  id BIGINT PRIMARY KEY,
  fighter_1_id BIGINT FOREIGN KEY,
  fighter_2_id BIGINT FOREIGN KEY,
  winner_id BIGINT FOREIGN KEY,
  status ENUM('PENDING', 'IN_PROGRESS', 'FINISHED', 'CANCELLED'),
  fight_type ENUM('EXHIBITION', 'TOURNAMENT', 'CHAMPIONSHIP'),
  scheduled_date TIMESTAMP,
  start_date TIMESTAMP,
  end_date TIMESTAMP,
  duration_minutes INT,
  rounds INT,
  result_type ENUM('KO', 'SUBMISSION', 'DECISION', 'DRAW')
);

-- Istorija događaja tokom mečka
CREATE TABLE fight_history (
  id BIGINT PRIMARY KEY,
  fight_id BIGINT FOREIGN KEY,
  fighter_id BIGINT FOREIGN KEY,
  round_number INT,
  event_type VARCHAR(50),
  event_description VARCHAR(500),
  event_timestamp TIMESTAMP
);

-- Pravila mečka
CREATE TABLE fight_rules (
  id BIGINT PRIMARY KEY,
  fight_id BIGINT FOREIGN KEY,
  rule_name VARCHAR(100),
  rule_description VARCHAR(500),
  rule_type VARCHAR(50)
);
```

#### Tournament Service Tables
```sql
-- Informacije o turnirima
CREATE TABLE tournament (
  id BIGINT PRIMARY KEY,
  name VARCHAR(200),
  description TEXT,
  start_date TIMESTAMP,
  end_date TIMESTAMP,
  tournament_type ENUM('KNOCKOUT', 'LEAGUE', 'ROUND_ROBIN'),
  status ENUM('PLANNING', 'ONGOING', 'FINISHED', 'CANCELLED'),
  max_participants INT,
  total_participants INT,
  winner_id BIGINT FOREIGN KEY
);

-- Učesnici turnira
CREATE TABLE tournament_participant (
  id BIGINT PRIMARY KEY,
  tournament_id BIGINT FOREIGN KEY,
  fighter_id BIGINT FOREIGN KEY,
  seed INT,
  status ENUM('ACTIVE', 'ELIMINATED', 'WINNER'),
  wins_count INT,
  losses_count INT
);

-- Bracket struktura
CREATE TABLE tournament_bracket (
  id BIGINT PRIMARY KEY,
  tournament_id BIGINT FOREIGN KEY,
  fight_id BIGINT FOREIGN KEY,
  round_number INT,
  match_number INT,
  fighter_1_id BIGINT FOREIGN KEY,
  fighter_2_id BIGINT FOREIGN KEY,
  winner_id BIGINT FOREIGN KEY,
  status ENUM('PENDING', 'ONGOING', 'FINISHED')
);
```

#### Statistics Service Tables
```sql
-- Ranking boraca
CREATE TABLE fighter_ranking (
  id BIGINT PRIMARY KEY,
  fighter_id BIGINT UNIQUE FOREIGN KEY,
  fighter_name VARCHAR(100),
  rank INT,
  rating_points INT,
  total_fights INT,
  wins_count INT,
  losses_count INT,
  win_percentage FLOAT
);

-- Leaderboard
CREATE TABLE leaderboard (
  id BIGINT PRIMARY KEY,
  fighter_id BIGINT FOREIGN KEY,
  fighter_name VARCHAR(100),
  position INT,
  total_wins INT,
  total_losses INT,
  total_draws INT,
  weight_class VARCHAR(40),
  last_fight_date TIMESTAMP
);

-- Sezonska statistika
CREATE TABLE season_statistics (
  id BIGINT PRIMARY KEY,
  season_year INT,
  fighter_id BIGINT FOREIGN KEY,
  fighter_name VARCHAR(100),
  season_wins INT,
  season_losses INT,
  season_draws INT,
  total_fights_this_season INT
);
```

---

## 4. Komunikacija Između Servisa

### Service-to-Service Communication (Feign)

```
API Gateway (8765)
    ↓
Fighter Service (8001)
    ├→ Uzima borce
    └→ Ažurira borce

Fight Service (8002)
    ├→ Kreira mečko
    └→ Simulira mečko
       ├→ Preuzmaje borce iz Fighter Service (Feign)
       └→ Ažurira mečko

Tournament Service (8003)
    ├→ Dodaje učesnike
    ├→ Generiše bracket
    └→ Kreira mečeve
       └→ Koristi Fight Service (Feign)

Statistics Service (8004)
    ├→ Ažurira rangove
    ├→ Preuzmaje borce iz Fighter Service (Feign)
    └→ Recalculira rangove
```

### Feign Konfiguracija

```java
@FeignClient(name = "fighter-service", url = "http://localhost:8001")
public interface FighterServiceClient {
    @GetMapping("/api/fighters/{id}")
    FighterInfoDTO getFighterById(@PathVariable Long id);
}
```

---

## 5. Tok Kompleksne Operacije: Simulacija Mečka

```
1. User poziva: POST /api/fights/{id}/simulate sa Bearer token

2. API Gateway primlja zahtev
   ├→ Validira JWT token
   ├→ Pronalazi routu za Fight Service
   └→ Prosleđuje zahtev

3. Fight Service prima zahtev
   ├→ Preuzmaje Fight iz baze (status mora biti PENDING)
   ├→ Preuzmaje Fighter1 kroz Feign iz Fighter Service
   ├→ Preuzmaje Fighter2 kroz Feign iz Fighter Service
   │
   ├→ PROBABILISTIČKI PRORAČUN:
   │  ├─ Fighter1 šansa = f(skillLevel, experience, wins/losses)
   │  ├─ Fighter2 šansa = f(skillLevel, experience, wins/losses)
   │  └─ Normalizuje na 0-100%
   │
   ├→ SIMULACIJA:
   │  ├─ Generiše random(0-100)
   │  ├─ Poredi sa Fighter1 šansom
   │  ├─ Određuje pobednika
   │  ├─ Generiše random resultType (KO/SUBMISSION/DECISION)
   │  └─ Generiše random fights duration
   │
   ├→ ISTORIJA:
   │  ├─ Kreira Fight History za Round 1 START
   │  ├─ Kreira Fight History za Round 2 START
   │  ├─ Kreira Fight History za KNOCKOUT/SUBMISSION/DECISION
   │  └─ Postavlja timestamp za svaki event
   │
   ├→ Ažurira Fight entitet:
   │  ├─ status = FINISHED
   │  ├─ winnerId = pobednikId
   │  ├─ resultType = tip rezultata
   │  ├─ startDate = trenutno vrijeme
   │  ├─ endDate = startDate + duration
   │  └─ durationMinutes = duration
   │
   └→ Vraća kompletnu Fight informaciju sa istorijom

4. API Gateway vraća odgovor
   └→ User dobija Fight sa todos detalja
```

---

## 6. Data Flow Diagram

```
User Apps (Web, Mobile)
        ↓ (HTTPS + JWT)
    ┌─────────────────────┐
    │   API GATEWAY       │
    │   (8765)            │
    │ - Auth              │
    │ - Routing           │
    │ - Load Balance      │
    └────┬─┬─┬─┬──────────┘
         │ │ │ │
    ┌────▼─┬─┴─┴─────────────────────┐
    │      │                         │
    │      │                         │
    │  ┌───▼────┐  ┌────────┐   ┌────▼──────┐
    │  │ Eureka │  │ Config │   │ Databases │
    │  │ (8761) │  │ (8888) │   │ (MySQL)  │
    │  └────────┘  └────────┘   └───────────┘
    │
    │
┌───▼─────────────────────────────────────────────┐
│           MICROSERVICES                         │
├──────────────┬──────────────┬────────────┬──────┤
│ Fighter      │ Fight        │ Tournament │ Stats │
│ (8001)       │ (8002)       │ (8003)     │ (8004)│
│              │              │            │       │
│ CRUD + Stats │ Probabilistic│ KNOCKOUT   │ Rating│
│              │ Simulation   │ Bracket    │ Calc  │
│              │ + History    │ Generation │       │
└──────────────┴──────────────┴────────────┴──────┘
        ↓            ↓             ↓          ↓
   ┌────────────────────────────────────────────┐
   │     Shared Database (fight_club)           │
   │                                            │
   │ ┌──────────┐ ┌──────────┐ ┌────────────┐ │
   │ │ Fighter  │ │ Fight    │ │ Tournament │ │
   │ │ Tables   │ │ Tables   │ │ Tables     │ │ 
   │ └──────────┘ └──────────┘ └────────────┘ │
   └────────────────────────────────────────────┘
```

---

## 7. Tehnološki Stack

| Komponenta | Verzija | Svrha |
|-----------|---------|--------|
| Java | 21 | Jezik |
| Spring Boot | 4.0.3 | Framework |
| Spring Cloud | 2025.1.0 | Orchestration |
| Spring Cloud Gateway | - | Routing |
| Spring Cloud Config | - | Config Management |
| Eureka | - | Service Discovery |
| OpenFeign | - | Service Communication |
| Spring Security | - | Authentication |
| JJWT | 0.12.3 | JWT Tokens |
| MySQL | 8.0 | Database |
| Docker | Latest | Containerization |
| Lombok | - | Code Generation |
| Spring Validation | - | Input Validation |

---

## 8. Deployment Topologija

```
┌─────────────────────────────────────────────────────────┐
│               Docker Container Network                  │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  ┌──────────────────────────────────────────────────┐   │
│  │ MySQL Container                                 │   │
│  │ - Port: 3306                                    │   │
│  │ - Database: fight_club                          │   │
│  │ - Persistent Volume: mysql_data                 │   │
│  └──────────────────────────────────────────────────┘   │
│                        ↓ (depends_on)                   │
│  ┌──────────────────────────────────────────────────┐   │
│  │ Eureka Server Container                         │   │
│  │ - Port: 8761                                    │   │
│  │ - Hostname: eureka-server                       │   │
│  │ - Health: /actuator/health                      │   │
│  └──────────────────────────────────────────────────┘   │
│         ↓ (depends_on)                                  │
│  ┌──────────────────────────────────────────────────┐   │
│  │ Config Server Container                        │   │
│  │ - Port: 8888                                    │   │
│  │ - Hostname: config-server                       │   │
│  │ - Volume: ./config-repo                         │   │
│  └──────────────────────────────────────────────────┘   │
│                    ↓ (depends_on)                       │
│  ┌─────────────────────────────────────────────────┐    │
│  │ Microservices Containers                       │    │
│  │                                                 │    │
│  │ • Fighter Service (8001)                        │    │
│  │ • Fight Service (8002)                          │    │
│  │ • Tournament Service (8003)                     │    │
│  │ • Statistics Service (8004)                     │    │
│  │                                                 │    │
│  │ Svi registrovani u Eureka-i                     │    │
│  └─────────────────────────────────────────────────┘    │
│                    ↓ (depends_on)                       │
│  ┌──────────────────────────────────────────────────┐   │
│  │ API Gateway Container                           │   │
│  │ - Port: 8765 (external)                         │   │
│  │ - Hostname: api-gateway                         │   │
│  │ - Routes: Sve 4 servisa                         │   │
│  └──────────────────────────────────────────────────┘   │
│                                                         │
└─────────────────────────────────────────────────────────┘
```

---

Kompletan sistem je preuzetne i spreman za deployment! 🚀

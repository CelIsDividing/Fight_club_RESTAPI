# API DOKUMENTACIJA

Kompletan pregled svih REST API endpoint-a.

## Opšte Informacije

### Base URL
- **Lokalno**: `http://localhost:8765`
- **Docker**: `http://localhost:8765`

### Autentifikacija
Svi endpoint-i zahtevaju JWT token u `Authorization` header-u:
```
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...
```

### Tipski odgovori

**Uspešan odgovor (200 OK):**
```json
{
  "data": {...},
  "status": "success",
  "timestamp": "2025-01-14T10:30:00Z"
}
```

**Greška (4xx, 5xx):**
```json
{
  "error": "Fighter not found",
  "status": "error",
  "code": 404
}
```

---

## 1. AUTENTIFIKACIJA

### 1.1 Login (Bez autentifikacije)

**Endpoint:** `POST /api/auth/login`

**Telo zahteva:**
```json
{
  "username": "fighter1"
}
```

**Odgovor (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJmaWdodGVyMSIsImlhdCI6MTcwNTAwMDAwMCwiZXhwIjoxNzA1MDAzNjAwfQ.sig",
  "username": "fighter1",
  "type": "Bearer"
}
```

**Napomene:**
- Koristiš bilo koji username - token će biti generisan
- Token važi 1 sat
- Koristi token sa "Bearer " prefiksom

### 1.2 Validacija Tokena (Bez autentifikacije)

**Endpoint:** `POST /api/auth/validate`

**Telo zahteva:**
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9..."
}
```

**Odgovor (200 OK - Validan):**
```json
{
  "valid": true,
  "username": "fighter1"
}
```

**Odgovor (200 OK - Nevalidan):**
```json
{
  "valid": false,
  "error": "Token has expired"
}
```

---

## 2. FIGHTER SERVICE (Port 8001)

### 2.1 Kreiraj Borca

**Endpoint:** `POST /api/fighters`

**Telo zahteva:**
```json
{
  "name": "Aleksandar Mitrović",
  "weightClass": "Heavyweight",
  "birthDate": "1995-03-12",
  "nationality": "Serbia",
  "experienceYears": 8,
  "skillLevel": 8
}
```

**Odgovor (201 Created):**
```json
{
  "id": 1,
  "name": "Aleksandar Mitrović",
  "weightClass": "Heavyweight",
  "birthDate": "1995-03-12",
  "nationality": "Serbia",
  "experienceYears": 8,
  "skillLevel": 8,
  "totalWins": 0,
  "totalLosses": 0,
  "totalDraws": 0,
  "status": "ACTIVE",
  "createdAt": "2025-01-14T10:30:00Z"
}
```

**Validacijske greške (400):**
- `name`: 2-100 karaktera, obavezno
- `skillLevel`: 0-10 range
- `experienceYears`: >= 0
- `birthDate`: Mora biti u prošlosti

### 2.2 Dobij Borca

**Endpoint:** `GET /api/fighters/{id}`

**Parametri:**
- `id` (path) - ID borca

**Odgovor (200 OK):**
```json
{
  "id": 1,
  "name": "Aleksandar Mitrović",
  "weightClass": "Heavyweight",
  "birthDate": "1995-03-12",
  "nationality": "Serbia",
  "experienceYears": 8,
  "skillLevel": 8,
  "totalWins": 5,
  "totalLosses": 2,
  "totalDraws": 0,
  "status": "ACTIVE",
  "stats": {
    "winRatio": 0.71,
    "knockoutRatio": 0.4,
    "averageFightDuration": 8.5
  }
}
```

**Greške:**
- 404 - Boraca nema

### 2.3 Dobij Sve Borce

**Endpoint:** `GET /api/fighters`

**Query Parametri:**
- `status` (optional) - ACTIVE, INACTIVE, RETIRED
- `weightClass` (optional) - Lightweight, Middleweight, Heavyweight, itd.
- `skillLevel` (optional) - Minimalni skill level

**Odgovor (200 OK):**
```json
{
  "data": [
    {
      "id": 1,
      "name": "Aleksandar Mitrović",
      "skillLevel": 8,
      "totalWins": 5,
      "totalLosses": 2
    },
    {
      "id": 2,
      "name": "Novak Đoković",
      "skillLevel": 9,
      "totalWins": 12,
      "totalLosses": 1
    }
  ],
  "count": 2
}
```

### 2.4 Dobij Najbolje Borce

**Endpoint:** `GET /api/fighters/top-fighters`

**Query Parametri:**
- `limit` (optional, default=10) - Koliko boraca da vratiš

**Odgovor (200 OK):**
```json
{
  "data": [
    {
      "rank": 1,
      "name": "Novak Đoković",
      "totalWins": 12,
      "totalLosses": 1,
      "skillLevel": 9
    },
    {
      "rank": 2,
      "name": "Aleksandar Mitrović",
      "totalWins": 5,
      "totalLosses": 2,
      "skillLevel": 8
    }
  ]
}
```

### 2.5 Pretraga po Imenu

**Endpoint:** `GET /api/fighters/search/by-name`

**Query Parametri:**
- `name` (required) - Deo imena za pretragu

**Odgovor (200 OK):**
```json
{
  "data": [
    {
      "id": 1,
      "name": "Aleksandar Mitrović",
      "weightClass": "Heavyweight"
    }
  ]
}
```

### 2.6 Pretraga po Statusu

**Endpoint:** `GET /api/fighters/search/by-status`

**Query Parametri:**
- `status` (required) - ACTIVE, INACTIVE, RETIRED

### 2.7 Pretraga po Nivou Veštine

**Endpoint:** `GET /api/fighters/search/by-skill-level`

**Query Parametri:**
- `minSkillLevel` (required) - Minimalni nivo (0-10)

### 2.8 Ažuriraj Borca

**Endpoint:** `PUT /api/fighters/{id}`

**Telo zahteva:**
```json
{
  "name": "Aleksandar Mitrović Jr.",
  "skillLevel": 9,
  "status": "ACTIVE"
}
```

**Odgovor (200 OK):** Ažurirani borač

### 2.9 Ažuriraj Pobede/Poraze

**Endpoint:** `PATCH /api/fighters/{id}/record`

**Query Parametri:**
- `result` (required) - WIN, LOSS, DRAW

**Logika:**
- WIN: `totalWins++`
- LOSS: `totalLosses++`
- DRAW: `totalDraws++`

**Odgovor (200 OK):**
```json
{
  "id": 1,
  "name": "Aleksandar Mitrović",
  "totalWins": 6,
  "totalLosses": 2,
  "totalDraws": 0
}
```

### 2.10 Obriši Borca

**Endpoint:** `DELETE /api/fighters/{id}`

**Odgovor (204 No Content):** Prazan odgovor

---

## 3. FIGHT SERVICE (Port 8002)

### 3.1 Rasporedi Mečko

**Endpoint:** `POST /api/fights/schedule`

**Query Parametri:**
- `fighter1Id` (required) - ID prvog borca
- `fighter2Id` (required) - ID drugog borca
- `fightType` (required) - EXHIBITION, TOURNAMENT, CHAMPIONSHIP

**Logika:**
1. Učitava podatke oba borca iz Fighter Service
2. Generiše probabilističke šanse:
   - Base = nivo veštine (0-10)
   - Bonus za iskustvo = godine * 0.1 (max 2)
   - Win ratio bonus = pobede / ukupno (max 2)
   - Finalna šansa = (šanse A) / (šanse A + šanse B) * 100
3. Kreira Fight sa statusom PENDING
4. Vraća šanse za oba borca

**Odgovor (201 Created):**
```json
{
  "id": 1,
  "fighter1": {
    "id": 1,
    "name": "Aleksandar Mitrović",
    "winProbability": 52.3
  },
  "fighter2": {
    "id": 2,
    "name": "Novak Đoković",
    "winProbability": 47.7
  },
  "status": "PENDING",
  "fightType": "EXHIBITION",
  "scheduledDate": "2025-01-21T10:30:00Z"
}
```

### 3.2 Dobij Mečko

**Endpoint:** `GET /api/fights/{id}`

**Odgovor (200 OK):**
```json
{
  "id": 1,
  "fighter1Id": 1,
  "fighter2Id": 2,
  "winnerId": 1,
  "status": "FINISHED",
  "resultType": "KO",
  "fightType": "EXHIBITION",
  "startDate": "2025-01-21T10:30:00Z",
  "endDate": "2025-01-21T10:45:00Z",
  "durationMinutes": 15,
  "rounds": 2
}
```

### 3.3 Dobij Sve Mečkove

**Endpoint:** `GET /api/fights`

**Query Parametri:**
- `status` (optional) - PENDING, IN_PROGRESS, FINISHED, CANCELLED

**Odgovor (200 OK):**
```json
{
  "data": [...],
  "count": 10
}
```

### 3.4 Simuliraj Mečko (KOMPLEKSNA OPERACIJA)

**Endpoint:** `POST /api/fights/{id}/simulate`

**Logika (VAŽNO):**
1. Učitava mečko sa statusom PENDING
2. Učitava borce i njih podatke iz Fighter Service
3. Poziva probabilistički kalkulator
4. Generiše random broj 0-100
5. Ako je random broj < fighter1 šansa → Fighter1 pobedi
6. Kreira random result tip: KO, SUBMISSION, DECISION
7. Generiše random duration
8. Kreira Fight History za svaki round
9. Postavlja status na FINISHED
10. Vraća završeni mečko

**Odgovor (200 OK):**
```json
{
  "id": 1,
  "fighter1Id": 1,
  "fighter1Name": "Aleksandar Mitrović",
  "fighter2Id": 2,
  "fighter2Name": "Novak Đoković",
  "winnerId": 1,
  "winnerName": "Aleksandar Mitrović",
  "status": "FINISHED",
  "resultType": "KO",
  "durationMinutes": 8,
  "rounds": 2,
  "history": [
    {
      "round": 1,
      "event": "ROUND_START",
      "timestamp": "2025-01-21T10:31:00Z"
    },
    {
      "round": 2,
      "event": "KNOCKOUT",
      "timestamp": "2025-01-21T10:39:00Z"
    }
  ]
}
```

### 3.5 Dobij Istoriju Mečka

**Endpoint:** `GET /api/fights/{id}/history`

**Odgovor (200 OK):**
```json
{
  "data": [
    {
      "id": 1,
      "round": 1,
      "event": "ROUND_START",
      "description": "Round 1 starts",
      "timestamp": "2025-01-21T10:31:00Z"
    },
    {
      "id": 2,
      "round": 1,
      "event": "POINTS",
      "description": "Fighter 1 gets 10 points",
      "timestamp": "2025-01-21T10:32:00Z"
    },
    {
      "id": 3,
      "round": 2,
      "event": "KNOCKOUT",
      "description": "Fighter 1 knocks out Fighter 2",
      "timestamp": "2025-01-21T10:39:00Z"
    }
  ]
}
```

### 3.6 Obriši Mečko

**Endpoint:** `DELETE /api/fights/{id}`

---

## 4. TOURNAMENT SERVICE (Port 8003)

### 4.1 Kreiraj Turnir

**Endpoint:** `POST /api/tournaments`

**Telo zahteva:**
```json
{
  "name": "European Championship 2026",
  "description": "Premier tournament",
  "startDate": "2026-04-01T10:00:00Z",
  "endDate": "2026-04-10T18:00:00Z",
  "tournamentType": "KNOCKOUT",
  "maxParticipants": 16
}
```

**Odgovor (201 Created):**
```json
{
  "id": 1,
  "name": "European Championship 2026",
  "status": "PLANNING",
  "tournamentType": "KNOCKOUT",
  "totalParticipants": 0,
  "maxParticipants": 16
}
```

### 4.2 Dobij Turnir

**Endpoint:** `GET /api/tournaments/{id}`

### 4.3 Dobij Sve Turnire

**Endpoint:** `GET /api/tournaments`

**Query Parametri:**
- `status` (optional) - PLANNING, ONGOING, FINISHED
- `type` (optional) - KNOCKOUT, LEAGUE, ROUND_ROBIN

### 4.4 Ažuriraj Turnir

**Endpoint:** `PUT /api/tournaments/{id}`

### 4.5 Dodaj Učesnika

**Endpoint:** `POST /api/tournaments/{tournamentId}/participants/{fighterId}`

**Logika:**
1. Učitava turnir
2. Provera da turnir nije popunjen (totalParticipants < maxParticipants)
3. Provera da borač već nije učesnik
4. Kreira TournamentParticipant sa seed = trenutni broj + 1
5. Inkrementira totalParticipants

**Odgovor (201 Created):**
```json
{
  "id": 1,
  "tournamentId": 1,
  "fighterId": 1,
  "fighterName": "Aleksandar Mitrović",
  "seed": 1,
  "status": "ACTIVE",
  "wins": 0,
  "losses": 0
}
```

### 4.6 Dobij Učesnike

**Endpoint:** `GET /api/tournaments/{tournamentId}/participants`

**Odgovor (200 OK):**
```json
{
  "data": [
    {
      "id": 1,
      "fighterName": "Aleksandar Mitrović",
      "seed": 1,
      "status": "ACTIVE",
      "wins": 0,
      "losses": 0
    },
    {
      "id": 2,
      "fighterName": "Novak Đoković",
      "seed": 2,
      "status": "ACTIVE",
      "wins": 0,
      "losses": 0
    }
  ]
}
```

### 4.7 Generiši Bracket (KOMPLEKSNA OPERACIJA)

**Endpoint:** `POST /api/tournaments/{tournamentId}/generate-bracket`

**Logika (KNOCKOUT FORMAT):**
1. Učitava turnir
2. Provera status = PLANNING
3. Učitava sve učesnike
4. Validacija >= 2 učesnika
5. Obriši stare bracket-e
6. Za svaki par učesnika (0-1, 2-3, itd):
   - Kreiraj TournamentBracket
   - Fighter1 = participants[i]
   - Fighter2 = participants[i+1]
   - RoundNumber = 1
   - Status = PENDING
7. Postavi tournament.status = ONGOING

**Odgovor (200 OK):**
```json
{
  "tournamentId": 1,
  "round": 1,
  "matches": [
    {
      "id": 1,
      "matchNumber": 1,
      "fighter1": "Aleksandar Mitrović",
      "fighter2": "Novak Đoković",
      "status": "PENDING",
      "winner": null
    },
    {
      "id": 2,
      "matchNumber": 2,
      "fighter1": "Rafael Nadal",
      "fighter2": "Roger Federer",
      "status": "PENDING",
      "winner": null
    }
  ]
}
```

### 4.8 Dobij Bracket

**Endpoint:** `GET /api/tournaments/{tournamentId}/bracket`

---

## 5. STATISTICS SERVICE (Port 8004)

### 5.1 Dobij Ranking Borca

**Endpoint:** `GET /api/statistics/rankings/{fighterId}`

**Odgovor (200 OK):**
```json
{
  "id": 1,
  "fighterId": 1,
  "fighterName": "Aleksandar Mitrović",
  "rank": 2,
  "ratingPoints": 85,
  "totalFights": 7,
  "wins": 5,
  "losses": 2,
  "winPercentage": 71.43
}
```

**Opis Metrike:**
- **Rating Points** = (pobede × 10) + (nivo veština × 5) + (iskustvo × 2)
- **Win Percentage** = (pobede / ukupno) × 100

### 5.2 Dobij Top 10 Boraca

**Endpoint:** `GET /api/statistics/rankings/top/10`

**Odgovor (200 OK):**
```json
{
  "data": [
    {
      "rank": 1,
      "fighterName": "Novak Đoković",
      "ratingPoints": 125,
      "wins": 12,
      "winPercentage": 92.3
    },
    {
      "rank": 2,
      "fighterName": "Aleksandar Mitrović",
      "ratingPoints": 85,
      "wins": 5,
      "winPercentage": 71.43
    }
  ]
}
```

### 5.3 Dobij Kompletan Ranking

**Endpoint:** `GET /api/statistics/rankings`

**Logika:**
1. Recalculate sve ranking-e
2. Sortiraj po ratingPoints (descending)
3. Dodeli rangove 1, 2, 3...
4. Vrati sortirans po rangu

### 5.4 Dobij Leaderboard

**Endpoint:** `GET /api/statistics/leaderboard`

**Odgovor (200 OK):**
```json
{
  "data": [
    {
      "position": 1,
      "fighterName": "Novak Đoković",
      "totalWins": 12,
      "totalLosses": 1,
      "totalDraws": 0,
      "weightClass": "Heavyweight",
      "lastFightDate": "2025-01-14T10:30:00Z"
    }
  ]
}
```

### 5.5 Dobij Leaderboard po Težinskoj Kategoriji

**Endpoint:** `GET /api/statistics/leaderboard/by-weight-class`

**Query Parametri:**
- `weightClass` (required) - Lightweight, Middleweight, Heavyweight

### 5.6 Ažuriraj Ranking

**Endpoint:** `PUT /api/statistics/rankings/{fighterId}`

**Logika:**
1. Učitava borca iz Fighter Service
2. Kreira/ažurira FighterRanking
3. Izračunava Rating Points
4. Win Percentage
5. Sortira s ostalim

### 5.7 Recalculate Svi Ranking-i

**Endpoint:** `POST /api/statistics/recalculate-rankings`

**Logika:**
1. Učitava sve FighterRanking-e
2. Sortiraj po ratingPoints
3. Dodeli rangove
4. Sačuvaj sve

**Odgovor (200 OK):**
```json
{
  "updated": 15,
  "newRankings": [...]
}
```

### 5.8 Ažuriraj Season Statistics

**Endpoint:** `POST /api/statistics/season/{fighterId}`

**Query Parametri:**
- `result` (required) - WIN, LOSS, DRAW

**Logika:**
1. Učitava/kreira SeasonStatistics za trenutnu godinu
2. Inkrementira seasonWins/seasonLosses/seasonDraws
3. Inkrementira totalFightsThisSeason

### 5.9 Dobij Season Statistics

**Endpoint:** `GET /api/statistics/season/{seasonYear}`

**Odgovor (200 OK):**
```json
{
  "data": [
    {
      "seasonYear": 2025,
      "fighterName": "Aleksandar Mitrović",
      "seasonWins": 3,
      "seasonLosses": 1,
      "seasonDraws": 0,
      "totalFights": 4
    }
  ]
}
```

---

## ERROR KODOVI

| Kod | Opis |
|-----|------|
| 200 | OK - Uspešan zahtev |
| 201 | Created - Resurs kreiran |
| 204 | No Content - Obrisano |
| 400 | Bad Request - Nevalidan input |
| 401 | Unauthorized - Nema tokena |
| 403 | Forbidden - Nema dozvole |
| 404 | Not Found - Resurs ne postoji |
| 409 | Conflict - Konflikt (npr. duplikat) |
| 500 | Internal Server Error - Greška na serveru |

---

## Testing sa Postman-om

1. **Import collection:**
   - Kreiraj novu Postman kolekciju
   - Dodaj sve endpoint-e iz ovog dokumenta

2. **Autentifikacija:**
   - Pre svakog zahteva, obezbedi token

3. **Test Scenario:**
   ```
   1. POST /api/auth/login → dobij token
   2. POST /api/fighters → kreiraj 2 borca
   3. POST /api/fights/schedule?fighter1Id=1&fighter2Id=2&fightType=EXHIBITION
   4. POST /api/fights/1/simulate → simuliraj mečko
   5. GET /api/statistics/rankings → vidi noverangove
   ```

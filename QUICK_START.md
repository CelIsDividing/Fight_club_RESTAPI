# QUICK START GUIDE

Najbrži način da pokrneš Fight Club sistem u 5 minuta.

## Za Lokalnu Razvojnu Okruženju (bez Docker-a)

### Terminal 1: MySQL
```bash
# Otvori MySQL i kreiraj bazu
mysql -u root -p
password: (enter)

create database fight_club;
use fight_club;
source database.sql;
exit;
```

### Terminal 2: Eureka Server
```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk\eureka-server
mvn spring-boot:run
```
Čekaj da vidiš: `Eureka Server started`

### Terminal 3: Config Server
```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk\config-server
mvn spring-boot:run
```

### Terminal 4: Fighter Service
```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk\fighter-service
mvn spring-boot:run
```

### Terminal 5: Fight Service
```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk\fight-service
mvn spring-boot:run
```

### Terminal 6: Tournament Service
```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk\tournament-service
mvn spring-boot:run
```

### Terminal 7: Statistics Service
```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk\statistics-service
mvn spring-boot:run
```

### Terminal 8: API Gateway
```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk\api-gateway
mvn spring-boot:run
```

**Čekaj da vidiš: Tomcat started on port 8765**

---

## Sa Docker-om (Preporučeno)

### 1. Build
```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk
mvn clean install -DskipTests
```

### 2. Docker Build
```bash
docker-compose build
```

### 3. Docker Run
```bash
docker-compose up
```

Čekaj 30 sekundi da se sve pokrene.

---

## Testiranje

### 1. Dobij Token
```bash
# U Postman-u ili curl-u:
POST http://localhost:8765/api/auth/login
Content-Type: application/json

{
  "username": "testuser"
}
```

Kopiriaj `token` vrednost.

### 2. Kreiraj Borca
```bash
POST http://localhost:8765/api/fighters
Authorization: Bearer <PASTE_TOKEN_HERE>
Content-Type: application/json

{
  "name": "John Fighter",
  "weightClass": "Heavyweight",
  "birthDate": "1990-01-01",
  "nationality": "USA",
  "experienceYears": 10,
  "skillLevel": 8
}
```

Zapamti ID (bi trebalo da bude `1`).

### 3. Kreiraj Drugog Borca
```bash
POST http://localhost:8765/api/fighters
Authorization: Bearer <TOKEN>
Content-Type: application/json

{
  "name": "Jane Fighter",
  "weightClass": "Heavyweight",
  "birthDate": "1992-05-15",
  "nationality": "UK",
  "experienceYears": 8,
  "skillLevel": 7
}
```

Zapamti ID (bi trebalo da bude `2`).

### 4. Rasporedi Mečko
```bash
POST http://localhost:8765/api/fights/schedule?fighter1Id=1&fighter2Id=2&fightType=EXHIBITION
Authorization: Bearer <TOKEN>
```

Zapamti ID mečka (bi trebalo da bude `1`).

### 5. Simuliraj Mečko (KOMPLEKSNA OPERACIJA!)
```bash
POST http://localhost:8765/api/fights/1/simulate
Authorization: Bearer <TOKEN>
```

Vidis rezultat sa:
- Pobednikom
- Tipom rezultata (KO, SUBMISSION, DECISION)
- Detaljnom istorijom mečka

### 6. Proveri Rangove
```bash
GET http://localhost:8765/api/statistics/rankings
Authorization: Bearer <TOKEN>
```

Vidis novi ranking sa calculiranim ratingPoints i win percentage!

---

## Shortcut Komande

### Zar samo Build
```bash
mvn clean install
```

### Samo Docker Build (bez Maven build-a)
```bash
docker-compose build
```

### Samo Docker Run
```bash
docker-compose up
```

### Docker Run u Background-u
```bash
docker-compose up -d
```

### Zaustavi Docker
```bash
docker-compose down
```

### Vidi Docker Logove
```bash
docker-compose logs -f api-gateway
```

### Obriši sve i počni iznova
```bash
docker-compose down -v
mvn clean
docker-compose build --no-cache
docker-compose up
```

---

## Šta Testiraj

✅ Login → dobij token
✅ Kreiraj borca → dobij ID
✅ Rasporedi mečko → simulacija
✅ Simuliraj mečko → random pobednik
✅ Dobij rangove → ažurirani rating points
✅ Dobij leaderboard → sortiran po pobedama

---

## Česti Problemi

**"Port 8761 already in use"**
- Ubij proces: `lsof -i :8761`

**"Cannot connect to MySQL"**
- Proveri da li je MySQL pokrenuta
- Ili koristi Docker MySQL

**"Feign client not found"**
- Čekaj da se Eureka pokrene
- Čekaj da se servisi registruju (30 sekundi)

**"Config not found"**
- Čekaj Config Server da se pokrene PRVO

**"Token expired"**
- Kreiraj novi token sa login endpoint-om

---

## Sledeći Koraci

1. ✅ Pokreni sistem
2. ✅ Testiraj sve endpoint-e
3. ✅ Kreiranj turnjira i simuliraj mečeve
4. 📝 Pre submisije: `mvn clean` (obriši target/)
5. 📦 ZIP projekat
6. 📤 Uploadaj na assignment platform

---

## Direktni URLs

| Servis | URL | Status |
|--------|-----|--------|
| API Gateway | http://localhost:8765 | Port 8765 |
| Eureka | http://localhost:8761 | Port 8761 |
| Config | http://localhost:8888 | Port 8888 |
| Fighter | http://localhost:8001 | Port 8001 |
| Fight | http://localhost:8002 | Port 8002 |
| Tournament | http://localhost:8003 | Port 8003 |
| Statistics | http://localhost:8004 | Port 8004 |
| MySQL | localhost:3306 | Port 3306 |

---

Ubac Build + Docker in 5 minuta! 🚀

# BUILD INSTRUKCIJE

Detaljne instrukcije za build, testiranje i deployment Fight Club sistema.

## 1. Maven Build

### Clean Build (uklanja sve stare fajlove)

```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk
mvn clean install -DskipTests
```

Rezultat: Generiše `target/` folder u svakom servisu sa JAR fajlovima.

### Build sa testiranjem (ako imaš testove)

```bash
mvn clean install
```

### Build samo parent projekta

```bash
mvn clean package
```

## 2. Provera Build-a

### Vidi da li su JAR fajlovi generirani

```bash
# Fighter Service
ls fighter-service\target\*.jar

# Fight Service  
ls fight-service\target\*.jar

# Tournament Service
ls tournament-service\target\*.jar

# Statistics Service
ls statistics-service\target\*.jar

# API Gateway
ls api-gateway\target\*.jar

# Config Server
ls config-server\target\*.jar

# Eureka Server
ls eureka-server\target\*.jar
```

## 3. Docker Build

### Build sve Docker slike

```bash
docker-compose build
```

To će:
- Učitati sve Dockerfile-e
- Build svaki kontejner
- Generiši slike: fight-club-fighter-service, fight-club-api-gateway, itd.

### Vidi sve generirane slike

```bash
docker images
```

## 4. Docker Run

### Pokreni sve servise

```bash
docker-compose up
```

`-d` flag za background pokretanje:
```bash
docker-compose up -d
```

### Čekaj da se sve pokrene

Eureka:      http://localhost:8761
Config:      http://localhost:8888
Fighters:    http://localhost:8765/api/fighters
API Gateway: http://localhost:8765

### Zaustavi sve servise

```bash
docker-compose down
```

### Obriši sve servise i volume-y

```bash
docker-compose down -v
```

## 5. Lokalni Setup (bez Docker-a)

### Pripremi bazu

```bash
# Otvori MySQL
mysql -u root -p

# Kreiraj bazu
create database fight_club;
use fight_club;

# Importuj schema
source database.sql;
```

### Pokreni Eureka (obavezno prvo)

```bash
cd eureka-server
mvn spring-boot:run
```

Čekaj da se pokrene: http://localhost:8761

### Pokreni Config Server (u novom terminalu)

```bash
cd config-server
mvn spring-boot:run
```

### Pokreni Fighter Service (u novom terminalu)

```bash
cd fighter-service
mvn spring-boot:run
```

Čekaj da se registruje u Eureka-i.

### Pokreni Fight Service (u novom terminalu)

```bash
cd fight-service
mvn spring-boot:run
```

### Pokreni Tournament Service (u novom terminalu)

```bash
cd tournament-service
mvn spring-boot:run
```

### Pokreni Statistics Service (u novom terminalu)

```bash
cd statistics-service
mvn spring-boot:run
```

### Pokreni API Gateway (u novom terminalu)

```bash
cd api-gateway
mvn spring-boot:run
```

## 6. Testiranje API-ja

### Login za token

```bash
curl -X POST http://localhost:8765/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser"}'
```

Odgovor:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImlhdCI6MTcwNTAwMDAwMCwiZXhwIjoxNzA1MDAzNjAwfQ.token...",
  "username": "testuser",
  "type": "Bearer"
}
```

### Kreiraj borca

```bash
curl -X POST http://localhost:8765/api/fighters \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Fighter",
    "weightClass": "Heavy",
    "birthDate": "1990-01-01",
    "nationality": "USA",
    "experienceYears": 10,
    "skillLevel": 8
  }'
```

### Kreiraj drugi borca (za mečko)

```bash
curl -X POST http://localhost:8765/api/fighters \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Jane Fighter",
    "weightClass": "Heavy",
    "birthDate": "1992-05-15",
    "nationality": "UK",
    "experienceYears": 8,
    "skillLevel": 7
  }'
```

### Rasporedi mečko

```bash
curl -X POST "http://localhost:8765/api/fights/schedule?fighter1Id=1&fighter2Id=2&fightType=EXHIBITION" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### Simuliraj mečko

```bash
curl -X POST http://localhost:8765/api/fights/1/simulate \
  -H "Authorization: Bearer YOUR_TOKEN"
```

Proverava probabilističku šansu i generiše rezultat!

### Dobij sve borce

```bash
curl -X GET http://localhost:8765/api/fighters \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### Dobij ranking

```bash
curl -X GET http://localhost:8765/api/statistics/rankings \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## 7. Debugging

### Vidi logove servisa

```bash
docker-compose logs fighter-service
docker-compose logs fight-service
docker-compose logs api-gateway
```

Real-time:
```bash
docker-compose logs -f fight-service
```

### Ako servis ne starta

1. Vidi port - možda je zauzet:
```bash
lsof -i :8001  # Fighter Service
lsof -i :8765  # API Gateway
```

2. Obriši sve i počni iznova:
```bash
docker-compose down -v
docker-compose build --no-cache
docker-compose up
```

3. Proveri connection:
```bash
# MySQL
mysql -u root -p fight_club

# Eureka
curl http://localhost:8761
```

## 8. Submission (Prebena Verzija)

1. **Obriši compiled fajlove:**
```bash
mvn clean
```

2. **Kreiraj ZIP bez target/ foldera:**
```bash
# Windows PowerShell
Compress-Archive -Path ./* -DestinationPath Fight_Club_RZK.zip -Exclude "target", ".git"

# ili sa 7-Zip
7z a -r Fight_Club_RZK.zip . -xr!target -xr!.git
```

3. **Ili direktno iz Explorer-a:**
- Selektuj sve fajlove
- Desni klik → Send to → Compressed folder
- Obriši `target/` foldera iz ZIP-a

4. **Upload na assignment platform**

## 9. Performance Tips

### Brži build

```bash
# Skip testove (ako su implementirani)
mvn clean install -DskipTests

# Parallel build
mvn clean install -T 1C -DskipTests
# -T 1C = 1 thread po core
```

### Brži Docker build

```bash
# Obriši dangling images
docker image prune

# Obriši stare kontejnere
docker container prune
```

## 10. Common Issues

### Greška: "Cannot connect to MySQL"
- Proveri da li je MySQL pokrenuta
- Ili koristiš Docker: `docker-compose up mysql`

### Greška: "Port 8761 already in use"
- Ubij proces na tom portu: `lsof -i :8761`
- Ili promeni port u application.properties

### Greška: "Config Server not found"
- Proveri da li je Config Server pokrenuta PRVO
- Čekaj 10 sekundi pre nego što pokućeš ostale servise

### Greška: "Feign client cannot reach Fighter Service"
- Proveri da li je Fighter Service registrovana u Eureka-i
- Vidi: http://localhost:8761

---

**QUICK START (Najbrži način):**

```bash
# 1. Build
mvn clean install -DskipTests

# 2. Docker
docker-compose build
docker-compose up

# 3. Otidi na http://localhost:8765 i počni da testiiraš!
```

# BUILD INSTRUCTIONS

Detailed instructions for building, testing and deploying the Fight Club system.

## 1. Maven Build

### Clean Build (removes all old files)

```bash
cd c:\Users\krist\Documents\Fakultet\Fight_club_rzk
mvn clean install -DskipTests
```

Result: Generates `target/` folder in each service with JAR files.

### Build with testing (if you have tests)

```bash
mvn clean install
```

### Build parent project only

```bash
mvn clean package
```

## 2. Verify Build

### Check if JAR files are generated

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

### Build all Docker images

```bash
docker-compose build
```

This will:
- Load all Dockerfiles
- Build each container
- Generate images: fight-club-fighter-service, fight-club-api-gateway, etc.

### View all generated images

```bash
docker images
```

## 4. Docker Run

### Start all services

```bash
docker-compose up
```

`-d` flag for background execution:
```bash
docker-compose up -d
```

### Wait for everything to start

Eureka:      http://localhost:8761
Config:      http://localhost:8888
Fighters:    http://localhost:8765/api/fighters
API Gateway: http://localhost:8765

### Stop all services

```bash
docker-compose down
```

### Delete all services and volumes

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

### Start Eureka (required first)

```bash
cd eureka-server
mvn spring-boot:run
```

Wait for startup: http://localhost:8761

### Start Config Server (in new terminal)

```bash
cd config-server
mvn spring-boot:run
```

### Start Fighter Service (in new terminal)

```bash
cd fighter-service
mvn spring-boot:run
```

Wait for registration in Eureka.

### Start Fight Service (in new terminal)

```bash
cd fight-service
mvn spring-boot:run
```

### Start Tournament Service (in new terminal)

```bash
cd tournament-service
mvn spring-boot:run
```

### Start Statistics Service (in new terminal)

```bash
cd statistics-service
mvn spring-boot:run
```

### Start API Gateway (in new terminal)

```bash
cd api-gateway
mvn spring-boot:run
```

## 6. API Testing

### Login for token

```bash
curl -X POST http://localhost:8765/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser"}'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJ0ZXN0dXNlciIsImlhdCI6MTcwNTAwMDAwMCwiZXhwIjoxNzA1MDAzNjAwfQ.token...",
  "username": "testuser",
  "type": "Bearer"
}
```

### Create a fighter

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

### Create second fighter (for fight)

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

### Schedule a fight

```bash
curl -X POST "http://localhost:8765/api/fights/schedule?fighter1Id=1&fighter2Id=2&fightType=EXHIBITION" \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### Simulate a fight

```bash
curl -X POST http://localhost:8765/api/fights/1/simulate \
  -H "Authorization: Bearer YOUR_TOKEN"
```

Checks probabilistic odds and generates result!

### Get all fighters

```bash
curl -X GET http://localhost:8765/api/fighters \
  -H "Authorization: Bearer YOUR_TOKEN"
```

### Get rankings

```bash
curl -X GET http://localhost:8765/api/statistics/rankings \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## 7. Debugging

### View service logs

```bash
docker-compose logs fighter-service
docker-compose logs fight-service
docker-compose logs api-gateway
```

Real-time:
```bash
docker-compose logs -f fight-service
```

### If service doesn't start

1. Check port - might be in use:
```bash
lsof -i :8001  # Fighter Service
lsof -i :8765  # API Gateway
```

2. Delete everything and start over:
```bash
docker-compose down -v
docker-compose build --no-cache
docker-compose up
```

3. Check connections:
```bash
# MySQL
mysql -u root -p fight_club

# Eureka
curl http://localhost:8761
```

## 8. Submission (Ready Version)

1. **Delete compiled files:**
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

3. **Or directly from Explorer:**
- Select all files
- Right click → Send to → Compressed folder
- Delete `target/` folder from ZIP

4. **Upload to assignment platform**

## 9. Performance Tips

### Faster build

```bash
# Skip tests (if implemented)
mvn clean install -DskipTests

# Parallel build
mvn clean install -T 1C -DskipTests
# -T 1C = 1 thread per core
```

### Brži Docker build

```bash
# Obriši dangling images
docker image prune

# Obriši stare kontejnere
docker container prune
```

## 10. Common Issues

### Error: "Cannot connect to MySQL"
- Check if MySQL is running
- Or use Docker: `docker-compose up mysql`

### Error: "Port 8761 already in use"
- Kill process on that port: `lsof -i :8761`
- Or change port in application.properties

### Error: "Config Server not found"
- Proveri da li je Config Server pokrenuta PRVO
- Wait 10 seconds before trying other services

### Error: "Feign client cannot reach Fighter Service"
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

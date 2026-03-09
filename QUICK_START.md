# QUICK START GUIDE

The fastest way to start the Fight Club system in 5 minutes.

## Local Development Environment (without Docker)

### Terminal 1: MySQL
```bash
# Open MySQL and create database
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
Wait to see: `Eureka Server started`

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

**Wait to see: Tomcat started on port 8765**

---

## With Docker (Recommended)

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

Wait 30 seconds for everything to start.

---

## Testing

### 1. Get Token
```bash
# In Postman or curl:
POST http://localhost:8765/api/auth/login
Content-Type: application/json

{
  "username": "testuser"
}
```

Copy the `token` value.

### 2. Create Fighter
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

Remember the ID (should be `1`).

### 3. Create Second Fighter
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

Remember the ID (should be `2`).

### 4. Schedule Fight
```bash
POST http://localhost:8765/api/fights/schedule?fighter1Id=1&fighter2Id=2&fightType=EXHIBITION
Authorization: Bearer <TOKEN>
```

Remember the fight ID (should be `1`).

### 5. Simulate Fight (COMPLEX OPERATION!)
```bash
POST http://localhost:8765/api/fights/1/simulate
Authorization: Bearer <TOKEN>
```

You see the result with:
- Winner
- Result type (KO, SUBMISSION, DECISION)
- Detailed fight history

### 6. Check Rankings
```bash
GET http://localhost:8765/api/statistics/rankings
Authorization: Bearer <TOKEN>
```

You see the new ranking with calculated ratingPoints and win percentage!

---

## Shortcut Commands

### Just Build
```bash
mvn clean install
```

### Just Docker Build (without Maven build)
```bash
docker-compose build
```

### Just Docker Run
```bash
docker-compose up
```

### Docker Run in Background
```bash
docker-compose up -d
```

### Stop Docker
```bash
docker-compose down
```

### View Docker Logs
```bash
docker-compose logs -f api-gateway
```

### Delete everything and start over
```bash
docker-compose down -v
mvn clean
docker-compose build --no-cache
docker-compose up
```

---

## What to Test

✅ Login → get token
✅ Create fighter → get ID
✅ Schedule fight → simulate
✅ Simulate fight → random winner
✅ Get rankings → updated rating points
✅ Get leaderboard → sorted by wins

---

## Common Issues

**"Port 8761 already in use"**
- Kill process: `lsof -i :8761`

**"Cannot connect to MySQL"**
- Check if MySQL is running
- Or use Docker MySQL

**"Feign client not found"**
- Wait for Eureka to start
- Wait for services to register (30 seconds)

**"Config not found"**
- Wait for Config Server to start FIRST

**"Token expired"**
- Create new token with login endpoint

---

## Next Steps

1. ✅ Start system
2. ✅ Test all endpoints
3. ✅ Create tournaments and simulate fights
4. 📝 Before submission: `mvn clean` (delete target/)
5. 📦 ZIP project
6. 📤 Upload to assignment platform

---

## Direct URLs

| Service | URL | Status |
|---------|-----|--------|
| API Gateway | http://localhost:8765 | Port 8765 |
| Eureka | http://localhost:8761 | Port 8761 |
| Config | http://localhost:8888 | Port 8888 |
| Fighter | http://localhost:8001 | Port 8001 |
| Fight | http://localhost:8002 | Port 8002 |
| Tournament | http://localhost:8003 | Port 8003 |
| Statistics | http://localhost:8004 | Port 8004 |
| MySQL | localhost:3306 | Port 3306 |

---

Build + Docker in 5 minutes! 🚀

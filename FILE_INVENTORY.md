# 📄 FAJL INVENTORY

Kompletna lista svih kreiranih fajlova sa lokacijama i veličinama.

---

## 📚 DOKUMENTACIONI FAJLOVI (7 fajlova)

| # | Fajl | Svrha | Linije |
|----|------|--------|---------|
| 1 | [README.md](README.md) | Opšte instrukcije, setup, API overview | ~200 |
| 2 | [API.md](API.md) | Detaljni REST API dokumentacija | ~400 |
| 3 | [BUILD.md](BUILD.md) | Build, Docker, deployment instrukcije | ~350 |
| 4 | [QUICK_START.md](QUICK_START.md) | Brzi start (5 minuta) | ~150 |
| 5 | [ARCHITECTURE.md](ARCHITECTURE.md) | Sistemska arhitektura, data flows | ~500 |
| 6 | [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) | Kompletan project summary | ~400 |
| 7 | [INDEX.md](INDEX.md) | Navigacijski index za svu dokumentaciju | ~300 |
| 8 | [CHECKLIST.md](CHECKLIST.md) | Checklist za odbanu | ~350 |

**TOTAL DOKUMENTACIJA:** ~2,600 linija

---

## 🐳 DOCKER FAJLOVI (8 fajlova)

| # | Fajl | Servis | Linije |
|----|------|--------|---------|
| 1 | [fighter-service/Dockerfile](fighter-service/Dockerfile) | Fighter Service | ~10 |
| 2 | [fight-service/Dockerfile](fight-service/Dockerfile) | Fight Service | ~10 |
| 3 | [tournament-service/Dockerfile](tournament-service/Dockerfile) | Tournament Service | ~10 |
| 4 | [statistics-service/Dockerfile](statistics-service/Dockerfile) | Statistics Service | ~10 |
| 5 | [api-gateway/Dockerfile](api-gateway/Dockerfile) | API Gateway | ~10 |
| 6 | [eureka-server/Dockerfile](eureka-server/Dockerfile) | Eureka Server | ~10 |
| 7 | [config-server/Dockerfile](config-server/Dockerfile) | Config Server | ~10 |
| 8 | [docker-compose.yml](docker-compose.yml) | Orchestration | ~180 |

**TOTAL DOCKER:** ~250 linija

---

## 🔧 KONFIGURACIONI FAJLOVI (7 fajlova)

| # | Fajl | Svrha |
|----|------|--------|
| 1 | [config-repo/fighter-service.properties](config-repo/fighter-service.properties) | Fighter Service config |
| 2 | [config-repo/fight-service.properties](config-repo/fight-service.properties) | Fight Service config |
| 3 | [config-repo/tournament-service.properties](config-repo/tournament-service.properties) | Tournament Service config |
| 4 | [config-repo/statistics-service.properties](config-repo/statistics-service.properties) | Statistics Service config |
| 5 | [api-gateway/src/main/resources/application.properties](api-gateway/src/main/resources/application.properties) | Gateway routes + JWT |
| 6 | [eureka-server/src/main/resources/application.properties](eureka-server/src/main/resources/application.properties) | Eureka config |
| 7 | [config-server/src/main/resources/application.properties](config-server/src/main/resources/application.properties) | Config Server config |

---

## 💾 BAZA PODATAKA (1 fajl)

| # | Fajl | Svrha | Linije |
|----|------|--------|---------|
| 1 | [database.sql](database.sql) | 11 tabela sa schema-om | ~200 |

---

## 🔌 POSTMAN COLLECTION (1 fajl)

| # | Fajl | Svrha |
|----|------|--------|
| 1 | [Fight_Club_API.postman_collection.json](Fight_Club_API.postman_collection.json) | JSON za Postman import |

---

## 🏗️ FIGHTER SERVICE (~800 linija Java koda)

| # | Fajl | Klasa | Svrha |
|----|------|--------|--------|
| 1 | src/.../model/Fighter.java | Fighter | Entity sa validacijom |
| 2 | src/.../model/FighterStats.java | FighterStats | Statistika entity |
| 3 | src/.../model/FighterAchievement.java | FighterAchievement | Achievements entity |
| 4 | src/.../dto/FighterDTO.java | FighterDTO | DTO sa validacijom |
| 5 | src/.../repository/FighterRepository.java | FighterRepository | Custom queries |
| 6 | src/.../service/FighterService.java | FighterService | 43+ metode |
| 7 | src/.../controller/FighterController.java | FighterController | 9 REST endpoint-a |
| 8 | src/.../exception/FighterNotFoundException.java | FighterNotFoundException | Custom exception |
| 9 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 10 | pom.xml | - | Maven konfiguracija |

---

## ⚔️ FIGHT SERVICE (~900 linija Java koda)

| # | Fajl | Klasa | Svrha |
|----|------|--------|--------|
| 1 | src/.../model/Fight.java | Fight | Fight entity |
| 2 | src/.../model/FightHistory.java | FightHistory | History tracking |
| 3 | src/.../model/FightRule.java | FightRule | Rules entity |
| 4 | src/.../dto/FightDTO.java | FightDTO | DTO sa probabilistima |
| 5 | src/.../dto/FighterInfoDTO.java | FighterInfoDTO | Fighter reference DTO |
| 6 | src/.../repository/FightRepository.java | FightRepository | Custom queries |
| 7 | src/.../repository/FightHistoryRepository.java | FightHistoryRepository | History queries |
| 8 | src/.../service/FightService.java | FightService | **PROBABILISTIČKI ALGORITAM** |
| 9 | src/.../controller/FightController.java | FightController | 8 REST endpoint-a |
| 10 | src/.../client/FighterServiceClient.java | FighterServiceClient | **Feign client** |
| 11 | src/.../exception/FightNotFoundException.java | FightNotFoundException | Custom exception |
| 12 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 13 | pom.xml | - | Maven konfiguracija |

---

## 🏆 TOURNAMENT SERVICE (~750 linija Java koda)

| # | Fajl | Klasa | Svrha |
|----|------|--------|--------|
| 1 | src/.../model/Tournament.java | Tournament | Tournament entity |
| 2 | src/.../model/TournamentParticipant.java | TournamentParticipant | Participant tracking |
| 3 | src/.../model/TournamentBracket.java | TournamentBracket | **Bracket struktura** |
| 4 | src/.../dto/TournamentDTO.java | TournamentDTO | Tournament DTO |
| 5 | src/.../repository/TournamentRepository.java | TournamentRepository | Custom queries |
| 6 | src/.../repository/TournamentParticipantRepository.java | TournamentParticipantRepository | Participant queries |
| 7 | src/.../repository/TournamentBracketRepository.java | TournamentBracketRepository | Bracket queries |
| 8 | src/.../service/TournamentService.java | TournamentService | **BRACKET GENERATOR** |
| 9 | src/.../controller/TournamentController.java | TournamentController | 10 REST endpoint-a |
| 10 | src/.../client/FightServiceClient.java | FightServiceClient | **Feign client** |
| 11 | src/.../exception/TournamentNotFoundException.java | TournamentNotFoundException | Custom exception |
| 12 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 13 | pom.xml | - | Maven konfiguracija |

---

## 📊 STATISTICS SERVICE (~850 linija Java koda)

| # | Fajl | Klasa | Svrha |
|----|------|--------|--------|
| 1 | src/.../model/FighterRanking.java | FighterRanking | Ranking entity |
| 2 | src/.../model/Leaderboard.java | Leaderboard | Leaderboard entity |
| 3 | src/.../model/SeasonStatistics.java | SeasonStatistics | Season stats entity |
| 4 | src/.../dto/FighterRankingDTO.java | FighterRankingDTO | Ranking DTO |
| 5 | src/.../dto/LeaderboardDTO.java | LeaderboardDTO | Leaderboard DTO |
| 6 | src/.../dto/FighterInfoDTO.java | FighterInfoDTO | Fighter reference |
| 7 | src/.../repository/FighterRankingRepository.java | FighterRankingRepository | Ranking queries |
| 8 | src/.../repository/LeaderboardRepository.java | LeaderboardRepository | Leaderboard queries |
| 9 | src/.../repository/SeasonStatisticsRepository.java | SeasonStatisticsRepository | Season queries |
| 10 | src/.../service/StatisticsService.java | StatisticsService | **RATING CALCULATION** |
| 11 | src/.../controller/StatisticsController.java | StatisticsController | 11 REST endpoint-a |
| 12 | src/.../client/FighterServiceClient.java | FighterServiceClient | **Feign client** |
| 13 | src/.../exception/StatisticsNotFoundException.java | StatisticsNotFoundException | Custom exception |
| 14 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 15 | pom.xml | - | Maven konfiguracija |

---

## 🔐 API GATEWAY (~400 linija Java koda)

| # | Fajl | Klasa | Svrha |
|----|------|--------|--------|
| 1 | src/.../security/JwtTokenProvider.java | JwtTokenProvider | **JWT token generation/validation** |
| 2 | src/.../security/JwtAuthenticationFilter.java | JwtAuthenticationFilter | **Token validation filter** |
| 3 | src/.../controller/AuthController.java | AuthController | Login/Validate endpoint-a |
| 4 | src/.../exception/UnauthorizedException.java | UnauthorizedException | Custom exception |
| 5 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 6 | pom.xml | - | Maven konfiguracija |
| 7 | src/.../resources/application.properties | - | **Gateway routes + JWT config** |

---

## 🎯 EUREKA SERVER (~100 linija)

| # | Fajl | Klasa | Svrha |
|----|------|--------|--------|
| 1 | src/.../EurekaServerApplication.java | EurekaServerApplication | Main + @EnableEurekaServer |
| 2 | src/main/resources/application.properties | - | Eureka konfiguracija |
| 3 | pom.xml | - | Maven konfiguracija |

---

## ⚙️ CONFIG SERVER (~100 linija)

| # | Fajl | Klasa | Svrha |
|----|------|--------|--------|
| 1 | src/.../ConfigServerApplication.java | ConfigServerApplication | Main + @EnableConfigServer |
| 2 | src/main/resources/application.properties | - | Config konfiguracija + Git URI |
| 3 | pom.xml | - | Maven konfiguracija |

---

## 📦 MAVEN POM FAJLOVI (8 fajlova)

| # | Fajl | Svrha |
|----|------|--------|
| 1 | pom.xml | **Parent POM** - verzija kontrola, properties, dependencies |
| 2 | fighter-service/pom.xml | Fighter Service Maven |
| 3 | fight-service/pom.xml | Fight Service Maven |
| 4 | tournament-service/pom.xml | Tournament Service Maven |
| 5 | statistics-service/pom.xml | Statistics Service Maven |
| 6 | api-gateway/pom.xml | API Gateway Maven |
| 7 | eureka-server/pom.xml | Eureka Server Maven |
| 8 | config-server/pom.xml | Config Server Maven |

---

## 📋 GIT CONFIG (5 fajlova)

| # | Fajl | Svrha |
|----|------|--------|
| 1 | config-repo/.git/ | Git repository za Config Server |
| 2 | config-repo/.gitconfig | Git konfiguracija |
| 3 | config-repo/fighter-service.properties | Fighter Service properties (committed) |
| 4 | config-repo/fight-service.properties | Fight Service properties (committed) |
| 5 | config-repo/tournament-service.properties | Tournament Service properties (committed) |
| 6 | config-repo/statistics-service.properties | Statistics Service properties (committed) |

---

## 📊 STATISTIKA UKUPNO

```
DOKUMENTACIJA:        ~2,600 linija (.md fajlova)
DOCKER KONFIGURACIJA: ~250 linija (Dockerfile-a + docker-compose)
JAVA KOD:             ~3,700 linija (sve klase, servisi, kontroler-i)
DATABASE:             ~200 linija (SQL schema)
POM FAJLOVI:          ~300 linija (Maven)
PROPERTIES:           ~200 linija (konfiguracija)
POSTMAN:              ~300 linija (JSON collection)

TOTAL:                ~7,550 linija
```

### Po Servisu:
- Fighter Service: ~800 linija Java + config
- Fight Service: ~900 linija Java + config
- Tournament Service: ~750 linija Java + config
- Statistics Service: ~850 linija Java + config
- API Gateway: ~400 linija Java + config
- Eureka Server: ~100 linija Java + config
- Config Server: ~100 linija Java + config

---

## 📁 FOLDER STRUKTURA

```
Fight_club_rzk/
├── 📄 README.md              [START HERE]
├── 📄 INDEX.md               [Navigacija]
├── 📄 QUICK_START.md
├── 📄 API.md
├── 📄 BUILD.md
├── 📄 ARCHITECTURE.md
├── 📄 PROJECT_SUMMARY.md
├── 📄 CHECKLIST.md
│
├── 📄 database.sql
├── 📄 docker-compose.yml
├── 📄 Fight_Club_API.postman_collection.json
├── 📄 pom.xml [PARENT]
│
├── fighter-service/
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/
│       ├── java/... [Fighter, FighterService, FighterController, etc]
│       └── resources/application.properties
│
├── fight-service/
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/
│       ├── java/... [Fight, FightService, FightController, etc]
│       └── resources/application.properties
│
├── tournament-service/
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/
│       ├── java/... [Tournament, TournamentService, etc]
│       └── resources/application.properties
│
├── statistics-service/
│   ├── pom.xml
│   ├── Dockerfile
│   └── src/main/
│       ├── java/... [FighterRanking, StatisticsService, etc]
│       └── resources/application.properties
│
├── api-gateway/
│   ├── pom.xml
│   ├── Dockerfile
│   ├── src/main/
│   │   ├── java/... [JwtTokenProvider, AuthController, etc]
│   │   └── resources/application.properties [ROUTES + JWT]
│   └── HELP.md
│
├── eureka-server/
│   ├── pom.xml
│   ├── Dockerfile
│   ├── src/main/
│   │   ├── java/.../EurekaServerApplication.java
│   │   └── resources/application.properties
│   └── HELP.md
│
├── config-server/
│   ├── pom.xml
│   ├── Dockerfile
│   ├── src/main/
│   │   ├── java/.../ConfigServerApplication.java
│   │   └── resources/application.properties
│   └── HELP.md
│
├── config-repo/ [GIT REPO]
│   ├── .git/
│   ├── fighter-service.properties [COMMITTED]
│   ├── fight-service.properties [COMMITTED]
│   ├── tournament-service.properties [COMMITTED]
│   └── statistics-service.properties [COMMITTED]
│
└── mvnw, mvnw.cmd [Maven wrapper]
```

---

## 🔐 KOMPLEKSNE KOMPONENTE

### Ključne Datoteke sa Kompleksnom Logikom:

1. **Probabilistički Mečevi**
   - File: `fight-service/src/main/java/.../service/FightService.java`
   - Metoda: `calculateWinProbabilities()` (~30 linija)
   - Metoda: `simulateFight()` (~50 linija)

2. **Bracket Generation**
   - File: `tournament-service/src/main/java/.../service/TournamentService.java`
   - Metoda: `generateBracket()` (~40 linija)

3. **Rating Calculation**
   - File: `statistics-service/src/main/java/.../service/StatisticsService.java`
   - Metoda: `updateFighterRanking()` (~30 linija)
   - Metoda: `recalculateAllRankings()` (~20 linija)

4. **JWT Authentication**
   - File: `api-gateway/src/main/java/.../security/JwtTokenProvider.java` (~100 linija)
   - File: `api-gateway/src/main/java/.../security/JwtAuthenticationFilter.java` (~50 linija)

---

## 📊 REPOSITORY STATS

```
Total Source Files (Java):     35 klase
Total Configuration Files:      7 .properties
Total XML Files:                8 pom.xml
Total Docker Files:             8 (Dockerfile + docker-compose)
Total Documentation:            8 .md fajlova
Total SQL:                      1 database.sql
Total JSON:                     1 Postman collection

GRAND TOTAL:                     68 fajlova
```

---

Svi fajlovi su kreirani, konfiguriran i spreman za build! 🚀

**Next Step:** `mvn clean install -DskipTests` → `docker-compose up`

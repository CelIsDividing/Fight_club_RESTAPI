# 📄 FILE INVENTORY

Complete list of all created files with locations and sizes.

---

## 📚 DOCUMENTATION FILES (7 files)

| # | File | Purpose | Lines |
|----|------|---------|----------|
| 1 | [README.md](README.md) | General instructions, setup, API overview | ~200 |
| 2 | [API.md](API.md) | Detailed REST API documentation | ~400 |
| 3 | [BUILD.md](BUILD.md) | Build, Docker, deployment instructions | ~350 |
| 4 | [QUICK_START.md](QUICK_START.md) | Quick start (5 minutes) | ~150 |
| 5 | [ARCHITECTURE.md](ARCHITECTURE.md) | System architecture, data flows | ~500 |
| 6 | [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) | Complete project summary | ~400 |
| 7 | [INDEX.md](INDEX.md) | Navigation index for all documentation | ~300 |
| 8 | [CHECKLIST.md](CHECKLIST.md) | Checklist for defense | ~350 |

**TOTAL DOCUMENTATION:** ~2,600 lines

---

## 🐳 DOCKER FILES (8 files)

| # | File | Service | Lines |
|----|------|---------|----------|
| 1 | [fighter-service/Dockerfile](fighter-service/Dockerfile) | Fighter Service | ~10 |
| 2 | [fight-service/Dockerfile](fight-service/Dockerfile) | Fight Service | ~10 |
| 3 | [tournament-service/Dockerfile](tournament-service/Dockerfile) | Tournament Service | ~10 |
| 4 | [statistics-service/Dockerfile](statistics-service/Dockerfile) | Statistics Service | ~10 |
| 5 | [api-gateway/Dockerfile](api-gateway/Dockerfile) | API Gateway | ~10 |
| 6 | [eureka-server/Dockerfile](eureka-server/Dockerfile) | Eureka Server | ~10 |
| 7 | [config-server/Dockerfile](config-server/Dockerfile) | Config Server | ~10 |
| 8 | [docker-compose.yml](docker-compose.yml) | Orchestration | ~180 |

**TOTAL DOCKER:** ~250 lines

---

## 🔧 CONFIGURATION FILES (7 files)

| # | File | Purpose |
|----|------|--------|
| 1 | [config-repo/fighter-service.properties](config-repo/fighter-service.properties) | Fighter Service config |
| 2 | [config-repo/fight-service.properties](config-repo/fight-service.properties) | Fight Service config |
| 3 | [config-repo/tournament-service.properties](config-repo/tournament-service.properties) | Tournament Service config |
| 4 | [config-repo/statistics-service.properties](config-repo/statistics-service.properties) | Statistics Service config |
| 5 | [api-gateway/src/main/resources/application.properties](api-gateway/src/main/resources/application.properties) | Gateway routes + JWT |
| 6 | [eureka-server/src/main/resources/application.properties](eureka-server/src/main/resources/application.properties) | Eureka config |
| 7 | [config-server/src/main/resources/application.properties](config-server/src/main/resources/application.properties) | Config Server config |

---

## 💾 DATABASE (1 file)

| # | File | Purpose | Lines |
|----|------|---------|----------|
| 1 | [database.sql](database.sql) | 11 tables with schema | ~200 |

---

## 🔌 POSTMAN COLLECTION (1 file)

| # | File | Purpose |
|----|------|----------|
| 1 | [Fight_Club_API.postman_collection.json](Fight_Club_API.postman_collection.json) | JSON for Postman import |

---

## 🏇 FIGHTER SERVICE (~800 lines of Java code)

| # | File | Class | Purpose |
|----|------|--------|----------|
| 1 | src/.../model/Fighter.java | Fighter | Entity with validation |
| 2 | src/.../model/FighterStats.java | FighterStats | Statistics entity |
| 3 | src/.../model/FighterAchievement.java | FighterAchievement | Achievements entity |
| 4 | src/.../dto/FighterDTO.java | FighterDTO | DTO with validation |
| 5 | src/.../repository/FighterRepository.java | FighterRepository | Custom queries |
| 6 | src/.../service/FighterService.java | FighterService | 43+ methods |
| 7 | src/.../controller/FighterController.java | FighterController | 9 REST endpoints |
| 8 | src/.../exception/FighterNotFoundException.java | FighterNotFoundException | Custom exception |
| 9 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 10 | pom.xml | - | Maven configuration |

---

## ⚔️ FIGHT SERVICE (~900 lines of Java code)

| # | File | Class | Purpose |
|----|------|--------|------------|
| 1 | src/.../model/Fight.java | Fight | Fight entity |
| 2 | src/.../model/FightHistory.java | FightHistory | History tracking |
| 3 | src/.../model/FightRule.java | FightRule | Rules entity |
| 4 | src/.../dto/FightDTO.java | FightDTO | DTO with probabilities |
| 5 | src/.../dto/FighterInfoDTO.java | FighterInfoDTO | Fighter reference DTO |
| 6 | src/.../repository/FightRepository.java | FightRepository | Custom queries |
| 7 | src/.../repository/FightHistoryRepository.java | FightHistoryRepository | History queries |
| 8 | src/.../service/FightService.java | FightService | **PROBABILISTIC ALGORITHM** |
| 9 | src/.../controller/FightController.java | FightController | 8 REST endpoints |
| 10 | src/.../client/FighterServiceClient.java | FighterServiceClient | **Feign client** |
| 11 | src/.../exception/FightNotFoundException.java | FightNotFoundException | Custom exception |
| 12 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 13 | pom.xml | - | Maven configuration |

---

## 🏆 TOURNAMENT SERVICE (~750 lines of Java code)

| # | File | Class | Purpose |
|----|------|--------|----------|
| 1 | src/.../model/Tournament.java | Tournament | Tournament entity |
| 2 | src/.../model/TournamentParticipant.java | TournamentParticipant | Participant tracking |
| 3 | src/.../model/TournamentBracket.java | TournamentBracket | **Bracket structure** |
| 4 | src/.../dto/TournamentDTO.java | TournamentDTO | Tournament DTO |
| 5 | src/.../repository/TournamentRepository.java | TournamentRepository | Custom queries |
| 6 | src/.../repository/TournamentParticipantRepository.java | TournamentParticipantRepository | Participant queries |
| 7 | src/.../repository/TournamentBracketRepository.java | TournamentBracketRepository | Bracket queries |
| 8 | src/.../service/TournamentService.java | TournamentService | **BRACKET GENERATOR** |
| 9 | src/.../controller/TournamentController.java | TournamentController | 10 REST endpoints |
| 10 | src/.../client/FightServiceClient.java | FighterServiceClient | **Feign client** |
| 11 | src/.../exception/TournamentNotFoundException.java | TournamentNotFoundException | Custom exception |
| 12 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 13 | pom.xml | - | Maven configuration |
| 1 | src/.../model/Tournament.java | Tournament | Tournament entity |
| 2 | src/.../model/TournamentParticipant.java | TournamentParticipant | Participant tracking |
| 3 | src/.../model/TournamentBracket.java | TournamentBracket | **Bracket struktura** |
| 4 | src/.../dto/TournamentDTO.java | TournamentDTO | Tournament DTO |
| 5 | src/.../repository/TournamentRepository.java | TournamentRepository | Custom queries |
| 6 | src/.../repository/TournamentParticipantRepository.java | TournamentParticipantRepository | Participant queries |
| 7 | src/.../repository/TournamentBracketRepository.java | TournamentBracketRepository | Bracket queries |
| 8 | src/.../service/TournamentService.java | TournamentService | **BRACKET GENERATOR** |
| 9 | src/.../controller/TournamentController.java | TournamentController | 10 REST endpoints |
| 10 | src/.../client/FightServiceClient.java | FightServiceClient | **Feign client** |
| 11 | src/.../exception/TournamentNotFoundException.java | TournamentNotFoundException | Custom exception |
| 12 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 13 | pom.xml | - | Maven konfiguracija |

---

## 📊 STATISTICS SERVICE (~850 lines of Java code)

| # | File | Class | Purpose |
|----|------|--------|----------|
| 1 | src/.../model/FighterRanking.java | FighterRanking | Ranking entity |
| 2 | src/.../model/Leaderboard.java | Leaderboard | Leaderboard entity |
| 3 | src/.../model/SeasonStatistics.java | SeasonStatistics | Season statistics entity |
| 4 | src/.../dto/FighterRankingDTO.java | FighterRankingDTO | Ranking DTO |
| 5 | src/.../dto/LeaderboardDTO.java | LeaderboardDTO | Leaderboard DTO |
| 6 | src/.../dto/FighterInfoDTO.java | FighterInfoDTO | Fighter reference |
| 7 | src/.../repository/FighterRankingRepository.java | FighterRankingRepository | Ranking queries |
| 8 | src/.../repository/LeaderboardRepository.java | LeaderboardRepository | Leaderboard queries |
| 9 | src/.../repository/SeasonStatisticsRepository.java | SeasonStatisticsRepository | Season queries |
| 10 | src/.../service/StatisticsService.java | StatisticsService | **RATING CALCULATION** |
| 11 | src/.../controller/StatisticsController.java | StatisticsController | 11 REST endpoints |
| 12 | src/.../client/FighterServiceClient.java | FighterServiceClient | **Feign client** |
| 13 | src/.../exception/StatisticsNotFoundException.java | StatisticsNotFoundException | Custom exception |
| 14 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 15 | pom.xml | - | Maven configuration |

---

## 🔐 API GATEWAY (~400 lines of Java code)

| # | File | Class | Purpose |
|----|------|--------|----------|
| 1 | src/.../security/JwtTokenProvider.java | JwtTokenProvider | **JWT token generation/validation** |
| 2 | src/.../security/JwtAuthenticationFilter.java | JwtAuthenticationFilter | **Token validation filter** |
| 3 | src/.../controller/AuthController.java | AuthController | Login/Validate endpoints |
| 4 | src/.../exception/UnauthorizedException.java | UnauthorizedException | Custom exception |
| 5 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 6 | pom.xml | - | Maven configuration |
| 7 | src/.../resources/application.properties | - | **Gateway routes + JWT config** |
| 1 | src/.../security/JwtTokenProvider.java | JwtTokenProvider | **JWT token generation/validation** |
| 2 | src/.../security/JwtAuthenticationFilter.java | JwtAuthenticationFilter | **Token validation filter** |
| 3 | src/.../controller/AuthController.java | AuthController | Login/Validate endpoints |
| 4 | src/.../exception/UnauthorizedException.java | UnauthorizedException | Custom exception |
| 5 | src/.../handler/GlobalExceptionHandler.java | GlobalExceptionHandler | Error handling |
| 6 | pom.xml | - | Maven konfiguracija |
| 7 | src/.../resources/application.properties | - | **Gateway routes + JWT config** |

---

## 🌟 EUREKA SERVER (~100 lines)

| # | File | Class | Purpose |
|----|------|--------|----------|
| 1 | src/.../EurekaServerApplication.java | EurekaServerApplication | Main + @EnableEurekaServer |
| 2 | src/main/resources/application.properties | - | Eureka configuration |
| 3 | pom.xml | - | Maven configuration |

---

## \u2684\ufe0f CONFIG SERVER (~100 lines)

| # | Fajl | Klasa | Svrha |
|----|------|--------|--------|
| 1 | src/.../ConfigServerApplication.java | ConfigServerApplication | Main + @EnableConfigServer |
| 2 | src/main/resources/application.properties | - | Config konfiguracija + Git URI |
| 3 | pom.xml | - | Maven konfiguracija |

---

## 📦 MAVEN POM FILES (8 files)

| # | File | Purpose |
|----|------|----------|
| 1 | pom.xml | **Parent POM** - Version control, properties, dependencies |
| 2 | fighter-service/pom.xml | Fighter Service Maven |
| 3 | fight-service/pom.xml | Fight Service Maven |
| 4 | tournament-service/pom.xml | Tournament Service Maven |
| 5 | statistics-service/pom.xml | Statistics Service Maven |
| 6 | api-gateway/pom.xml | API Gateway Maven |
| 7 | eureka-server/pom.xml | Eureka Server Maven |
| 8 | config-server/pom.xml | Config Server Maven |
| 1 | pom.xml | **Parent POM** - verzija kontrola, properties, dependencies |
| 2 | fighter-service/pom.xml | Fighter Service Maven |
| 3 | fight-service/pom.xml | Fight Service Maven |
| 4 | tournament-service/pom.xml | Tournament Service Maven |
| 5 | statistics-service/pom.xml | Statistics Service Maven |
| 6 | api-gateway/pom.xml | API Gateway Maven |
| 7 | eureka-server/pom.xml | Eureka Server Maven |
| 8 | config-server/pom.xml | Config Server Maven |

---

## 📋 GIT CONFIG (6 files)

| # | File | Purpose |
|----|------|----------|
| 1 | config-repo/.git/ | Git repository for Config Server |
| 2 | config-repo/.gitconfig | Git configuration |
| 3 | config-repo/fighter-service.properties | Fighter Service properties (committed) |
| 4 | config-repo/fight-service.properties | Fight Service properties (committed) |
| 5 | config-repo/tournament-service.properties | Tournament Service properties (committed) |
| 6 | config-repo/statistics-service.properties | Statistics Service properties (committed) |
| 1 | config-repo/.git/ | Git repository za Config Server |
| 2 | config-repo/.gitconfig | Git konfiguracija |
| 3 | config-repo/fighter-service.properties | Fighter Service properties (committed) |
| 4 | config-repo/fight-service.properties | Fight Service properties (committed) |
| 5 | config-repo/tournament-service.properties | Tournament Service properties (committed) |
| 6 | config-repo/statistics-service.properties | Statistics Service properties (committed) |

---

## 📊 OVERALL STATISTICS

```
DOKUMENTACIJA:        ~2,600 linija (.md fajlova)
DOCKER KONFIGURACIJA: ~250 linija (Dockerfile-a + docker-compose)
JAVA CODE:            ~3,700 lines (all classes, services, controllers)
DATABASE:             ~200 linija (SQL schema)
POM FAJLOVI:          ~300 linija (Maven)
PROPERTIES:           ~200 linija (konfiguracija)
POSTMAN:              ~300 linija (JSON collection)

TOTAL:                ~7,550 linija
```

### By Service:
- Fighter Service: ~800 lines Java + config
- Fight Service: ~900 lines Java + config
- Tournament Service: ~750 lines Java + config
- Statistics Service: ~850 lines Java + config
- API Gateway: ~400 lines Java + config
- Eureka Server: ~100 lines Java + config
- Config Server: ~100 lines Java + config

---

## 📁 FOLDER STRUCTURE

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

## 🔐 COMPLEX COMPONENTS

### Key Files with Complex Logic:

1. **Probabilistic Fights**
   - File: `fight-service/src/main/java/.../service/FightService.java`
   - Method: `calculateWinProbabilities()` (~30 lines)
   - Method: `simulateFight()` (~50 lines)

2. **Bracket Generation**
   - File: `tournament-service/src/main/java/.../service/TournamentService.java`
   - Method: `generateBracket()` (~40 lines)

3. **Rating Calculation**
   - File: `statistics-service/src/main/java/.../service/StatisticsService.java`
   - Method: `updateFighterRanking()` (~30 lines)
   - Method: `recalculateAllRankings()` (~20 lines)

4. **JWT Authentication**
   - File: `api-gateway/src/main/java/.../security/JwtTokenProvider.java` (~100 lines)
   - File: `api-gateway/src/main/java/.../security/JwtAuthenticationFilter.java` (~50 lines)

---

## 📊 REPOSITORY STATS

```
Total Source Files (Java):     35 classes
Total Configuration Files:      7 .properties
Total XML Files:                8 pom.xml
Total Docker Files:             8 (Dockerfile + docker-compose)
Total Documentation:            8 .md files
Total SQL:                      1 database.sql
Total JSON:                     1 Postman collection

GRAND TOTAL:                     68 files
```

---

All files are created, configured and ready to build! 🚀

**Next Step:** `mvn clean install -DskipTests` → `docker-compose up`

# 📚 DOCUMENTATION INDEX

Complete overview of all documentation and resources for the Fight Club system.

---

## 🚀 Getting Started

### For Quick Start (5 minutes)
👉 Read: [QUICK_START.md](QUICK_START.md)
- Simplest instructions
- Step-by-step
- For local or Docker setup

### For Detailed Understanding
👉 Read in order:
1. [README.md](README.md) - General overview
2. [ARCHITECTURE.md](ARCHITECTURE.md) - How the system works
3. [API.md](API.md) - All endpoints
4. [BUILD.md](BUILD.md) - Build and deployment

---

## 📋 Documentation by Topic

### 1. 🏠 General Information
| Document | Purpose |
|----------|---------|
| [README.md](README.md) | Initial overview, local setup, Docker |
| [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) | Complete summary of everything |
| [QUICK_START.md](QUICK_START.md) | Quick start in 5 minutes |

### 2. 🏗️ Architecture & Design
| Document | Purpose |
|----------|---------|
| [ARCHITECTURE.md](ARCHITECTURE.md) | System architecture, data flows, services |
| Diagrams | Service topology, database schema |
| Communication | Feign, Eureka, Config Server |

### 3. 🔌 API Documentation
| Document | Purpose |
|----------|---------|
| [API.md](API.md) | All REST endpoints with examples |
| Categorized Endpoints | Fighter, Fight, Tournament, Statistics |
| [Fight_Club_API.postman_collection.json](Fight_Club_API.postman_collection.json) | Postman collection (import directly) |
| Error Codes | All possible HTTP status codes |

### 4. 🔨 Build & Deployment
| Document | Purpose |
|----------|---------|
| [BUILD.md](BUILD.md) | Maven build, Docker, testing |
| Docker Instructions | docker-compose up, logs, debugging |
| Submissions | How to package for submission |

### 5. 🎯 Complex Operations
| Operation | File | Location |
|-----------|------|---------|
| Probabilistic Fights | [ARCHITECTURE.md](ARCHITECTURE.md#5) | "#5 Complex Operations Flow" |
| Bracket Generation | [API.md](API.md) | "#4.7 Generate Bracket" |
| Rating Calculation | [API.md](API.md) | "#5 Statistics Service" |

---

## 🗂️ Project Structure

```
Fight_club_rzk/
├── README.md                          ← Start here!
├── QUICK_START.md                     ← Quick start
├── BUILD.md                           ← Build instructions
├── API.md                             ← API reference
├── ARCHITECTURE.md                    ← System architecture
├── PROJECT_SUMMARY.md                 ← Complete summary
├── INDEX.md                           ← This file (navigation)
├── Fight_Club_API.postman_collection.json  ← Postman import
│
├── [4 MICROSERVICES]
│   ├── fighter-service/
│   ├── fight-service/
│   ├── tournament-service/
│   └── statistics-service/
│
├── [INFRASTRUCTURE]
│   ├── api-gateway/
│   ├── eureka-server/
│   ├── config-server/
│   └── config-repo/
│
├── database.sql                       ← Database schema
├── docker-compose.yml                 ← Docker orchestration
├── pom.xml                           ← Parent Maven
└── mvnw, mvnw.cmd                    ← Maven wrapper
```

---

## 🎓 Learning & Understanding

### If You Need Answer to:

**"How do we start the system?"**
→ [QUICK_START.md](QUICK_START.md)

**"What are all the available endpoints?"**
→ [API.md](API.md) - Complete overview with examples

**"How do fights and chances work?"**
→ [ARCHITECTURE.md](ARCHITECTURE.md#2) - Section "Fight Service"
→ [API.md](API.md#34) - "Simulate Fight"

**"How is the tournament bracket generated?"**
→ [ARCHITECTURE.md](ARCHITECTURE.md#2) - "Tournament Service"
→ [API.md](API.md#47) - "Generate Bracket"

**"How are fighters ranked?"**
→ [ARCHITECTURE.md](ARCHITECTURE.md#2) - "Statistics Service"
→ [API.md](API.md#5) - "Statistics Section"

**"How is the system architected?"**
→ [ARCHITECTURE.md](ARCHITECTURE.md) - Complete overview

**"How do I fix build errors?"**
→ [BUILD.md](BUILD.md#7) - "Common Issues"

**"How do I test in Postman?"**
→ [Fight_Club_API.postman_collection.json](Fight_Club_API.postman_collection.json)
→ [API.md](API.md) - "Testing with Postman"

---

## 🔍 Quick Search

### By Microservices

**Fighter Service (8001)**
- README.md → Section "Fighter Service"
- ARCHITECTURE.md → Section "#2 Microservices"
- API.md → Section "#2 FIGHTER SERVICE"

**Fight Service (8002)** - COMPLEX!
- README.md → "Complex Operations"
- ARCHITECTURE.md → "Fight Service" with probabilistic algorithm
- API.md → "#3 FIGHT SERVICE"

**Tournament Service (8003)** - COMPLEX!
- README.md → "Tournaments with automatic bracket"
- ARCHITECTURE.md → "Tournament Service" with algorithm
- API.md → "#4 TOURNAMENT SERVICE"

**Statistics Service (8004)** - COMPLEX!
- ARCHITECTURE.md → "Statistics Service" with rating formula
- API.md → "#5 STATISTICS SERVICE"

---

## 💾 Database

**Schema:**
→ [DATABASE.md](database.sql) - 11 tables

**By Service:**
- Fighter: 3 tables
- Fight: 3 tables
- Tournament: 3 tables
- Statistics: 2 tables

**Diagram:**
→ [ARCHITECTURE.md](ARCHITECTURE.md#3) - "#3 Database"

---

## 🐳 Docker

**Commands:**
→ [QUICK_START.md](QUICK_START.md) - "With Docker"
→ [BUILD.md](BUILD.md) - "#3 Docker Build" and "#4 Docker Run"

**Topology:**
→ [ARCHITECTURE.md](ARCHITECTURE.md#8) - "#8 Deployment Topology"

**docker-compose.yml:**
→ [docker-compose.yml](docker-compose.yml) - 7 services + MySQL

---

## 🔐 JWT & Security

**How it works:**
→ [ARCHITECTURE.md](ARCHITECTURE.md#5) - "API Gateway section"

**Examples:**
→ [API.md](API.md#1) - "Authentication"

**Endpoints:**
→ [API.md](API.md#1) - "Login" and "Validate Token"

---

## 🧪 Testing

**Sa Postman-om:**
→ [API.md](API.md) - Dno sekcije "Testing sa Postman-om"

**Collection:**
→ [Fight_Club_API.postman_collection.json](Fight_Club_API.postman_collection.json)

**Test Scenario:**
→ [QUICK_START.md](QUICK_START.md#testiranje) - "Testiranje sekcija"

---

## 📤 Submission

**Pre submisije:**
→ [BUILD.md](BUILD.md#8) - "#8 Submission"

**Koraci:**
1. `mvn clean` - Obriši compiled fajlove
2. `Compress-Archive` - ZIP bez target/
3. Upload na assignment platform

---

## 🆘 Troubleshooting

**Port je zauzet?**
→ [BUILD.md](BUILD.md#7) - "Common Issues"

**MySQL ne radi?**
→ [BUILD.md](BUILD.md#7) - "Cannot connect to MySQL"

**Config Server ne radi?**
→ [BUILD.md](BUILD.md#7) - "Config Server not found"

**Feign error?**
→ [BUILD.md](BUILD.md#7) - "Feign client cannot reach"

---

## 📊 Validacija Projekta

Projekt zadovoljava sve zahteve:

✅ **4+ Microservices**
- Fighter (CRUD + Statistics)
- Fight (Mečevi sa Probabilistikom)
- Tournament (Turniri sa Bracket Generation)
- Statistics (Rangiranje + Leaderboard)
- API Gateway
- Eureka
- Config Server

✅ **Kompleksne Operacije**
- Probabilistički proračun šansi
- Turnir bracket generisanje
- Rating points kalkulacija

✅ **Database**
- 11 tabela sa proper relationships
- Database per service principle

✅ **Docker**
- 7 Dockerfile-a
- docker-compose.yml sa dependency redosledom

✅ **Dokumentacija**
- README, API, BUILD, ARCHITECTURE
- Postman collection
- Project Summary

---

## 🔗 Brzine Linkove

| Opis | Link |
|------|------|
| Početak | [README.md](README.md) |
| Brzi Start | [QUICK_START.md](QUICK_START.md) |
| API Reference | [API.md](API.md) |
| Arhitektura | [ARCHITECTURE.md](ARCHITECTURE.md) |
| Build Guide | [BUILD.md](BUILD.md) |
| Summary | [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) |
| Postman | [Fight_Club_API.postman_collection.json](Fight_Club_API.postman_collection.json) |
| Database | [database.sql](database.sql) |

---

## 💡 Saveti za Učenje

1. **Započnite sa [QUICK_START.md](QUICK_START.md)** - Najjednostavnije
2. **Pokrenite sistem** - Prvo lokalno, zatim Docker
3. **Testirajte endpoint-e** - Koristite Postman collection
4. **Čitajte [API.md](API.md)** - Razumevanje svakog endpoint-a
5. **Dubinski [ARCHITECTURE.md](ARCHITECTURE.md)** - Kako sve radi zajedno

---

## 🎯 Redosled Čitanja

Za **brz početak** (1 sat):
1. README.md - 10 min
2. QUICK_START.md - 5 min
3. Pokreni sistem - 30 min
4. Testiraj u Postman-u - 15 min

Za **detaljno razumevanje** (4 sata):
1. ARCHITECTURE.md - 1 sat
2. API.md - 1 sat
3. BUILD.md - 30 min
4. Praktično testiranje - 1.5 sat

Za **modification/debug** (po potrebi):
- Čitaj relevantne sekcije iz dokumenatcije
- Potraži u source code
- Vidi troubleshooting guide

---

## 📞 Za Pomoć

Ako nemaš odgovor:

1. **Proverite dokumentaciju** - Svi dokumenti su dostupni
2. **Čitaj [BUILD.md](BUILD.md#7)** - Common issues
3. **Pokrenite komande** - Test sami sistem
4. **Čitaj izvornu kod** - Detaljno implementacija

---

Sve je dokumentovano i spreman! 🚀

**Napomena:** Svi fajlovi su `.md` (Markdown) i `.json` - lako se otvaraju u bilo kojem editoru.

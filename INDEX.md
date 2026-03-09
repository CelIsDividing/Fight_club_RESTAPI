# 📚 DOKUMENTACIJSKI INDEX

Kompletan pregled sve dokumentacije i resursa za Fight Club sistem.

---

## 🚀 Početni Koraci

### Za Brzi Start (5 minuta)
👉 Čitaj: [QUICK_START.md](QUICK_START.md)
- Najjednostavnije instrukcije
- Korak-po-korak
- Za lokalni setup ili Docker

### Za Detaljno Razumevanje
👉 Čitaj redom:
1. [README.md](README.md) - Opšti pregled
2. [ARCHITECTURE.md](ARCHITECTURE.md) - Kako sistem radi
3. [API.md](API.md) - Svi endpoint-i
4. [BUILD.md](BUILD.md) - Build i deployment

---

## 📋 Dokumentacija po Temi

### 1. 🏠 Opšte Informacije
| Dokument | Svrha |
|----------|-------|
| [README.md](README.md) | Početni pregled, lokalni setup, Docker |
| [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) | Kompletna summary svega |
| [QUICK_START.md](QUICK_START.md) | Brzi start u 5 minuta |

### 2. 🏗️ Arhitektura & Dizajn
| Dokument | Svrha |
|----------|-------|
| [ARCHITECTURE.md](ARCHITECTURE.md) | Sistemska arhitektura, data flows, servisi |
| Dijagrams | Service topology, database schema |
| Komunikacija | Feign, Eureka, Config Server |

### 3. 🔌 API Dokumentacija
| Dokument | Svrha |
|----------|-------|
| [API.md](API.md) | Svi REST endpoint-i sa primeri |
| Categorized Endpoints | Fighter, Fight, Tournament, Statistics |
| [Fight_Club_API.postman_collection.json](Fight_Club_API.postman_collection.json) | Postman collection (import direktno) |
| Error Codes | Svi mogući HTTP status kodovi |

### 4. 🔨 Build & Deployment
| Dokument | Svrha |
|----------|-------|
| [BUILD.md](BUILD.md) | Maven build, Docker, testiranje |
| Docker Instrukcije | docker-compose up, logs, debugging |
| Submissions | Kako spakirati za predaju |

### 5. 🎯 Kompleksne Operacije
| Operacija | Fajl | Linija |
|-----------|------|-------|
| Probabilistički Mečevi | [ARCHITECTURE.md](ARCHITECTURE.md#5) | "#5 Tok Kompleksne Operacije" |
| Bracket Generation | [API.md](API.md) | "#4.7 Generiši Bracket" |
| Rating Calculation | [API.md](API.md) | "#5 Statistics Service" |

---

## 🗂️ Projektna Struktura

```
Fight_club_rzk/
├── README.md                          ← Počnite ovde!
├── QUICK_START.md                     ← Brzi start
├── BUILD.md                           ← Build instrukcije
├── API.md                             ← API reference
├── ARCHITECTURE.md                    ← Sistemska arhitektura
├── PROJECT_SUMMARY.md                 ← Kompletan summary
├── INDEX.md                           ← Ovaj fajl (navigacija)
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

## 🎓 Učenje & Razumevanje

### Ako Tebi Trebam Odgovor na:

**"Kako da pokrenemo sistem?"**
→ [QUICK_START.md](QUICK_START.md)

**"Koji su svi endpoint-i dostupni?"**
→ [API.md](API.md) - Kompletan pregled sa primeri

**"Kako rade mečevi i šanse?"**
→ [ARCHITECTURE.md](ARCHITECTURE.md#2) - Sekcija "Fight Service"
→ [API.md](API.md#34) - "Simuliraj Mečko"

**"Kako se generiše turnir bracket?"**
→ [ARCHITECTURE.md](ARCHITECTURE.md#2) - "Tournament Service"
→ [API.md](API.md#47) - "Generiši Bracket"

**"Kako se rangiraju borci?"**
→ [ARCHITECTURE.md](ARCHITECTURE.md#2) - "Statistics Service"
→ [API.md](API.md#5) - "Statistics Sekcija"

**"Kako je sistem arhitekturiran?"**
→ [ARCHITECTURE.md](ARCHITECTURE.md) - Kompletan pregled

**"Kako fejlam srediti build greške?"**
→ [BUILD.md](BUILD.md#7) - "Common Issues"

**"Kako da testiram u Postman-u?"**
→ [Fight_Club_API.postman_collection.json](Fight_Club_API.postman_collection.json)
→ [API.md](API.md) - "Testing sa Postman-om"

---

## 🔍 Brza Pretraga

### Po Microservices

**Fighter Service (8001)**
- README.md → Sekcija "Fighter Service"
- ARCHITECTURE.md → Sekcija "#2 Microservices"
- API.md → Sekcija "#2 FIGHTER SERVICE"

**Fight Service (8002)** - KOMPLEKSNA!
- README.md → "Kompleksne Operacije"
- ARCHITECTURE.md → "Fight Service" sa probabilističkim algoritmom
- API.md → "#3 FIGHT SERVICE"

**Tournament Service (8003)** - KOMPLEKSNA!
- README.md → "Turniri sa automatskim bracket"
- ARCHITECTURE.md → "Tournament Service" sa algoritmom
- API.md → "#4 TOURNAMENT SERVICE"

**Statistics Service (8004)** - KOMPLEKSNA!
- ARCHITECTURE.md → "Statistics Service" sa rating formulom
- API.md → "#5 STATISTICS SERVICE"

---

## 💾 Baza Podataka

**Šema:**
→ [DATABASE.md](database.sql) - 11 tabela

**Po Servisu:**
- Fighter: 3 tabele
- Fight: 3 tabele
- Tournament: 3 tabele
- Statistics: 2 tabele

**Dijagram:**
→ [ARCHITECTURE.md](ARCHITECTURE.md#3) - "#3 Baza Podataka"

---

## 🐳 Docker

**Komande:**
→ [QUICK_START.md](QUICK_START.md) - "Sa Docker-om"
→ [BUILD.md](BUILD.md) - "#3 Docker Build" i "#4 Docker Run"

**Topologija:**
→ [ARCHITECTURE.md](ARCHITECTURE.md#8) - "#8 Deployment Topologija"

**docker-compose.yml:**
→ [docker-compose.yml](docker-compose.yml) - 7 servisa + MySQL

---

## 🔐 JWT & Security

**Kako radi:**
→ [ARCHITECTURE.md](ARCHITECTURE.md#5) - "API Gateway sekcija"

**Primeri:**
→ [API.md](API.md#1) - "Autentifikacija"

**Endpoints:**
→ [API.md](API.md#1) - "Login" i "Validate Token"

---

## 🧪 Testiranje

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

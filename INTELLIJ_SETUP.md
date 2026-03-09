# 🚀 POKRETANJE U INTELLIJ IDEA-U

Detaljne instrukcije za pokretanje Fight Club projekta u IntelliJ IDEA.

---

## 1️⃣ OTVARANJE PROJEKTA

### Korak 1: Otvori IntelliJ IDEA

1. Pokreni IntelliJ
2. Izaberi **File → Open** (ili **File → New → Project from Existing Sources**)
3. Navigiraj do: `c:\Users\krist\Documents\Fakultet\Fight_club_rzk`
4. Klikni **Open**

### Korak 2: Čekaj Indexiranje

IntelliJ će:
- ✅ Učitati `pom.xml` (detektuj Maven projekat)
- ✅ Automatski preuzeti dependencies
- ✅ Indeksirati kod (~2 minuta)

**Čekaj zelenu statusnu liniju na dnu** ("Indexing completed")

---

## 2️⃣ KONFIGURACIJA JAVA SDK-a

### Provera Java Verzije

1. **File → Project Structure** (Ctrl + Alt + Shift + S)
2. Levo klikni na **Project**
3. Proverite:
   - **SDK** → Trebalo bi "21" ili novije
   - Ako nema → klikni **Edit** → **Add SDK** → **Download JDK**
   - Izaberi **Amazon Corretto 21** ili **Oracle JDK 21**
   - Klikni **Download → OK**

---

## 3️⃣ POKRETANJE SERVISA U INTELLIJ-U

### ✅ Najjednostavnije: Koristi Maven Run Configurations

#### Korak 1: Konfiguracija za Eureka Server

1. **Run → Edit Configurations** (Ctrl + Alt + Shift + D)
2. Klikni **+** → Izaberi **Maven**
3. Popuni:
   - **Name**: `Eureka Server`
   - **Run**: `cd eureka-server && mvn spring-boot:run`
   - **Working directory**: `$ProjectFileDir$`
   - Klikni **OK**

4. Kreiraj još 6 konfiguracija za sve servise:
   - **Config Server**: `cd config-server && mvn spring-boot:run`
   - **Fighter Service**: `cd fighter-service && mvn spring-boot:run`
   - **Fight Service**: `cd fight-service && mvn spring-boot:run`
   - **Tournament Service**: `cd tournament-service && mvn spring-boot:run`
   - **Statistics Service**: `cd statistics-service && mvn spring-boot:run`
   - **API Gateway**: `cd api-gateway && mvn spring-boot:run`

**Ili direktnije:**

#### Korak 2: Pokreni direktno iz Main klase

1. Desno klikni na fajl:
   - `eureka-server/src/main/java/.../EurekaServerApplication.java`
2. Izaberi **Run 'EurekaServerApplication'**
3. **Čekaj da se pokrene** (~15 sekundi)

**Idealno - Eureka bi trebalo videti na `http://localhost:8761`**

---

## 4️⃣ POKRETANJE SVI SERVISA REDOSLEDOM

### Redosled Pokretanja:

```
1. ✅ Eureka Server (8761)         [obavezno prvo]
   ↓ (čekaj 10 sekundi)

2. ✅ Config Server (8888)         [čekaj da se registruje]
   ↓ (čekaj 10 sekundi)

3. ✅ Fighter Service (8001)
4. ✅ Fight Service (8002)
5. ✅ Tournament Service (8003)
6. ✅ Statistics Service (8004)
   ↓ (čekaj da se svi registruju - 30 sekundi)

7. ✅ API Gateway (8765)           [zadnje jer zavisi od svih]
```

### Kako Pokrenuti Svaki Servis:

#### Verzija 1: Kroz IntelliJ UI

1. **View → Tool Windows → Services** (ili Alt + 8)
2. Vidiš sve Spring servise
3. Desno klikni na servis → **Run**

#### Verzija 2: Kroz Main Klase

1. Nađi se u `src/main/java` za svaki servis
2. Desno klikni na `*Application.java` → **Run '...'**

#### Verzija 3: Terminal u IntelliJ-u

1. **View → Tool Windows → Terminal** (Alt + F12)
2. Pokreni u različitim terminalima:

```bash
# Terminal 1: Eureka
cd eureka-server
mvnw spring-boot:run

# Terminal 2: Config Server
cd ../config-server
mvnw spring-boot:run

# Terminal 3: Fighter Service
cd ../fighter-service
mvnw spring-boot:run

# (itd za ostale)

# Terminal 7: API Gateway (ZADNJE)
cd ../api-gateway
mvnw spring-boot:run
```

---

## 5️⃣ PROVERA DA LI SERVISI RADE

### Eureka Dashboard

```
http://localhost:8761
```

Trebalo bi videti sve registrovane servise:
- ✅ FIGHTER-SERVICE
- ✅ FIGHT-SERVICE
- ✅ TOURNAMENT-SERVICE
- ✅ STATISTICS-SERVICE
- ✅ API-GATEWAY

### Config Server Status

```
http://localhost:8888
```

### API Gateway

```
http://localhost:8765
```

---

## 6️⃣ TESTIRANJE API-JA U INTELLIJ-U

### Koristi Ugrađeni HTTP Client

#### Korak 1: Kreiraj `.http` fajl

1. **File → New → HTTP Request**
2. Ili jednostavno napravi `test.http` u root foldera

#### Korak 2: Napiši zahtev

```http
### 1. Login
POST http://localhost:8765/api/auth/login
Content-Type: application/json

{
  "username": "testuser"
}

### 2. Kreiraj Borca
POST http://localhost:8765/api/fighters
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...
Content-Type: application/json

{
  "name": "John Fighter",
  "weightClass": "Heavyweight",
  "birthDate": "1990-01-01",
  "nationality": "USA",
  "experienceYears": 10,
  "skillLevel": 8
}

### 3. Dobij sve Borce
GET http://localhost:8765/api/fighters
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...

### 4. Rasporedi Mečko
POST http://localhost:8765/api/fights/schedule?fighter1Id=1&fighter2Id=2&fightType=EXHIBITION
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...

### 5. Simuliraj Mečko ⚡
POST http://localhost:8765/api/fights/1/simulate
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...

### 6. Dobij Rankings
GET http://localhost:8765/api/statistics/rankings
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...
```

#### Korak 3: Pokreni zahteve

- Klikni **Play** dugme pored zahteva
- Rezultat će se videti u panel-u desno

---

## 7️⃣ RUN KONFIGURACIJA - NAPREDNO

### All-in-One: Pokreni Sve Odjednom

1. **Run → Edit Configurations**
2. Klikni **+** → **Compound**
3. Naziv: `All Services`
4. Dodaj sve servise redosledom
5. Klikni **OK**
6. **Run → All Services** ili Shift + F10

---

## 8️⃣ DEBUGGING

### Ako Servis Faila:

#### Korak 1: Vidi Error Log

1. Desno klikni na servis u Services panelu
2. Klikni **Edit Configuration**
3. Vidi "Output" tab

#### Korak 2: Postavi Breakpoint

```
1. Klikni na liniji broja u kodu
2. Pokreni servis u Debug modu (Shift + F9)
3. Kada kod dosegne breakpoint, pauzira se
```

#### Korak 3: Common Greške

- **"Port 8761 already in use"**
  - Drugi servis je već na tom portu
  - Vidi [BUILD.md](BUILD.md#7)

- **"Cannot connect to Config Server"**
  - Config Server mora biti pokrenuta PRVI
  - Čekaj da vidis "Started ConfigServerApplication"

- **"Feign client not found"**
  - Eureka nije pokrenuta
  - Vidi Eureka dashboard na 8761

---

## 9️⃣ KEYBOARD SHORTCUTS U INTELLIJ-U

| Akcija | Shortcut |
|--------|----------|
| Run | Shift + F10 |
| Debug | Shift + F9 |
| Stop | Ctrl + F2 |
| View Services | Alt + 8 |
| View Terminal | Alt + F12 |
| Project Structure | Ctrl + Alt + Shift + S |
| Edit Configurations | Ctrl + Alt + Shift + D |
| Search File | Ctrl + Shift + O |
| Find in Code | Ctrl + F |

---

## 🔟 PUNO KORISTAN PANEL-I

### Services Panel (Alt + 8)
- Vidiš sve Spring servise
- Jednostavno start/stop

### Terminal (Alt + F12)
- Direktno pokreni Maven komande
- Više terminala odjednom

### Run/Debug Console
- Vidis logove u realnom vremenu
- Može se pretraživati

### Database Tool
- Konektuj se na MySQL
- Proverite tabele i podatke

---

## 🎯 KOMPLETAN WORKFLOW

```
1. Otvori IntelliJ
   └─ File → Open → Fight_club_rzk folder

2. Čekaj Indexiranje
   └─ Status bar → "Indexing completed"

3. Pokreni Redosledom:
   
   Terminal 1:
   └─ cd eureka-server
   └─ .\mvnw spring-boot:run
   └─ Čekaj "... started on port 8761"
   
   Terminal 2:
   └─ cd config-server
   └─ .\mvnw spring-boot:run
   └─ Čekaj "... started on port 8888"
   
   Terminal 3-6: (igra redosled)
   └─ fighter-service (8001)
   └─ fight-service (8002)
   └─ tournament-service (8003)
   └─ statistics-service (8004)
   
   Terminal 7:
   └─ api-gateway
   └─ .\mvnw spring-boot:run
   └─ Čekaj "... started on port 8765"

4. Proverite Servise
   └─ http://localhost:8761 (Eureka)
   
5. Testiraj API
   └─ Kreiraj test.http
   └─ Pokreni zahteve via HTTP Client
   
6. Vidiš Rezultate
   └─ API responses u IntelliJ-u
```

---

## 💡 SAVETI

### Za Brži Development:

1. **Koristi "Hot Reload"**
   - Promenite kod
   - Pritisnite Ctrl + Shift + F10
   - Servis će se restartovati bez manual pokretanja

2. **Watch Files** (Alt + F12 u Terminalu)
   ```bash
   mvnw spring-boot:run -DwatchFiles
   ```
   - Automatski restarta na promeni koda

3. **Logujem Napolje**
   - Postavi breakpoints
   - Korisiti "Evaluate Expression" (Ctrl + F8)
   - Debug sa System.out.println()

4. **Vidi Dependency Tree**
   - Desno klikni pom.xml → **Analyze → Show Dependencies**

---

## 📊 VIDIM ALL RUNNING SERVICES

U **Services** panelu (Alt + 8):

```
▶ Spring Boot Apps
  ├─ ✅ EurekaServerApplication (8761)
  ├─ ✅ ConfigServerApplication (8888)
  ├─ ✅ FighterServiceApplication (8001)
  ├─ ✅ FightServiceApplication (8002)
  ├─ ✅ TournamentServiceApplication (8003)
  ├─ ✅ StatisticsServiceApplication (8004)
  └─ ✅ ApiGatewayApplication (8765)

Svaki sa status:
🟢 RUNNING
⏸️ STOPPED
🔴 FAILED
```

---

## 🎉 READY TO GO!

Sada imas kompletan Fight Club sistem pokrenuta u IntelliJ-u:

✅ Svi servisi pokrenut
✅ Eureka pokazuje sve registrovane servise
✅ API Gateway na 8765 radi
✅ HTTP Client u IntelliJ-u za testiranje
✅ Logovi dostupni u realnom vremenu

---

**Sledeće korake:**

1. Proverite [QUICK_START.md](QUICK_START.md) za API primere
2. Kreiraj `.http` fajl i testiraj sve endpoint-e
3. Vidiš rezultate u IntelliJ-u
4. Kreniraj kreiranjem borca i simulacijom mečka!

Sretno! 🚀

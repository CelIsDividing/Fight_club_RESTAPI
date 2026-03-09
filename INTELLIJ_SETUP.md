# 🚀 RUNNING IN INTELLIJ IDEA

Detailed instructions for running the Fight Club project in IntelliJ IDEA.

---

## 1️⃣ OPENING THE PROJECT

### Step 1: Open IntelliJ IDEA

1. Launch IntelliJ
2. Select **File → Open** (or **File → New → Project from Existing Sources**)
3. Navigate to: `c:\Users\krist\Documents\Fakultet\Fight_club_rzk`
4. Click **Open**

### Step 2: Wait for Indexing

IntelliJ will:
- ✅ Load `pom.xml` (detect Maven project)
- ✅ Automatically download dependencies
- ✅ Index the code (~2 minutes)

**Wait for the green status bar at the bottom** ("Indexing completed")

---

## 2️⃣ JAVA SDK CONFIGURATION

### Checking Java Version

1. **File → Project Structure** (Ctrl + Alt + Shift + S)
2. Click on **Project** in the left panel
3. Verify:
   - **SDK** → Should be "21" or newer
   - If missing → Click **Edit** → **Add SDK** → **Download JDK**
   - Select **Amazon Corretto 21** or **Oracle JDK 21**
   - Click **Download → OK**

---

## 3️⃣ RUNNING SERVICES IN INTELLIJ

### ✅ Simplest Method: Use Maven Run Configurations

#### Step 1: Configuration for Eureka Server

1. **Run → Edit Configurations** (Ctrl + Alt + Shift + D)
2. Click **+** → Select **Maven**
3. Fill in:
   - **Name**: `Eureka Server`
   - **Run**: `cd eureka-server && mvn spring-boot:run`
   - **Working directory**: `$ProjectFileDir$`
   - Click **OK**

4. Create 6 more configurations for all services:
   - **Config Server**: `cd config-server && mvn spring-boot:run`
   - **Fighter Service**: `cd fighter-service && mvn spring-boot:run`
   - **Fight Service**: `cd fight-service && mvn spring-boot:run`
   - **Tournament Service**: `cd tournament-service && mvn spring-boot:run`
   - **Statistics Service**: `cd statistics-service && mvn spring-boot:run`
   - **API Gateway**: `cd api-gateway && mvn spring-boot:run`

**Or more directly:**

#### Step 2: Run directly from the Main class

1. Right-click on the file:
   - `eureka-server/src/main/java/.../EurekaServerApplication.java`
2. Select **Run 'EurekaServerApplication'**
3. **Wait for it to start** (~15 seconds)

**Ideally - Eureka should be visible at `http://localhost:8761`**

---

## 4️⃣ RUNNING ALL SERVICES IN ORDER

### Startup Order:

```
1. ✅ Eureka Server (8761)         [mandatory first]
   ↓ (wait 10 seconds)

2. ✅ Config Server (8888)         [wait to register]
   ↓ (wait 10 seconds)

3. ✅ Fighter Service (8001)
4. ✅ Fight Service (8002)
5. ✅ Tournament Service (8003)
6. ✅ Statistics Service (8004)
   ↓ (wait for all to register - 30 seconds)

7. ✅ API Gateway (8765)           [last as it depends on all]
```

### How to Run Each Service:

#### Option 1: Through IntelliJ UI

1. **View → Tool Windows → Services** (or Alt + 8)
2. See all Spring services
3. Right-click on service → **Run**

#### Option 2: Through Main Classes

1. Navigate to `src/main/java` for each service
2. Right-click on `*Application.java` → **Run '...'**

#### Option 3: Terminal in IntelliJ

1. **View → Tool Windows → Terminal** (Alt + F12)
2. Run in different terminals:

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

# (etc for others)

# Terminal 7: API Gateway (LAST)
cd ../api-gateway
mvnw spring-boot:run
```

---

## 5️⃣ VERIFYING SERVICES ARE RUNNING

### Eureka Dashboard

```
http://localhost:8761
```

You should see all registered services:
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

## 6️⃣ TESTING THE API IN INTELLIJ

### Use the Built-in HTTP Client

#### Step 1: Create a `.http` file

1. **File → New → HTTP Request**
2. Or simply create `test.http` in the root folder

#### Step 2: Write a request

```http
### 1. Login
POST http://localhost:8765/api/auth/login
Content-Type: application/json

{
  "username": "testuser"
}

### 2. Create a Fighter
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

### 3. Get All Fighters
GET http://localhost:8765/api/fighters
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...

### 4. Schedule a Fight
POST http://localhost:8765/api/fights/schedule?fighter1Id=1&fighter2Id=2&fightType=EXHIBITION
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...

### 5. Simulate a Fight ⚡
POST http://localhost:8765/api/fights/1/simulate
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...

### 6. Get Rankings
GET http://localhost:8765/api/statistics/rankings
Authorization: Bearer eyJhbGciOiJIUzUxMiJ9...
```

#### Step 3: Run the requests

- Click the **Play** button next to the request
- Results will appear in the panel on the right

---

## 7️⃣ RUN CONFIGURATION - ADVANCED

### All-in-One: Run All Services at Once

1. **Run → Edit Configurations**
2. Click **+** → **Compound**
3. Name: `All Services`
4. Add all services in order
5. Click **OK**
6. **Run → All Services** or Shift + F10

---

## 8️⃣ DEBUGGING

### If a Service Fails:

#### Step 1: View Error Log

1. Right-click on service in Services panel
2. Click **Edit Configuration**
3. View the "Output" tab

#### Step 2: Set a Breakpoint

```
1. Click on the line number in the code
2. Run the service in Debug mode (Shift + F9)
3. When the code reaches the breakpoint, it will pause
```

#### Step 3: Common Errors

- **"Port 8761 already in use"**
  - Another service is already on that port
  - See [BUILD.md](BUILD.md#7)

- **"Cannot connect to Config Server"**
  - Config Server must be started FIRST
  - Wait to see "Started ConfigServerApplication"

- **"Feign client not found"**
  - Eureka is not running
  - Check Eureka dashboard at 8761

---

## 9️⃣ INTELLIJ KEYBOARD SHORTCUTS

| Action | Shortcut |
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

## 🔟 VERY USEFUL PANELS

### Services Panel (Alt + 8)
- See all Spring services
- Easy start/stop

### Terminal (Alt + F12)
- Run Maven commands directly
- Multiple terminals at once

### Run/Debug Console
- View logs in real time
- Can be searched

### Database Tool
- Connect to MySQL
- Check tables and data

---

## 🎯 COMPLETE WORKFLOW

```
1. Open IntelliJ
   └─ File → Open → Fight_club_rzk folder

2. Wait for Indexing
   └─ Status bar → "Indexing completed"

3. Run in Order:
   
   Terminal 1:
   └─ cd eureka-server
   └─ .\mvnw spring-boot:run
   └─ Wait "... started on port 8761"
   
   Terminal 2:
   └─ cd config-server
   └─ .\mvnw spring-boot:run
   └─ Wait "... started on port 8888"
   
   Terminal 3-6: (any order)
   └─ fighter-service (8001)
   └─ fight-service (8002)
   └─ tournament-service (8003)
   └─ statistics-service (8004)
   
   Terminal 7:
   └─ api-gateway
   └─ .\mvnw spring-boot:run
   └─ Wait "... started on port 8765"

4. Check Services
   └─ http://localhost:8761 (Eureka)
   
5. Test API
   └─ Create test.http
   └─ Run requests via HTTP Client
   
6. View Results
   └─ API responses in IntelliJ
```

---

## 💡 TIPS

### For Faster Development:

1. **Use "Hot Reload"**
   - Change code
   - Press Ctrl + Shift + F10
   - Service will restart without manual startup

2. **Watch Files** (Alt + F12 in Terminal)
   ```bash
   mvnw spring-boot:run -DwatchFiles
   ```
   - Automatically restarts on code change

3. **Debugging Tips**
   - Set breakpoints
   - Use "Evaluate Expression" (Ctrl + F8)
   - Debug with System.out.println()

4. **View Dependency Tree**
   - Right-click pom.xml → **Analyze → Show Dependencies**

---

## 📊 SEE ALL RUNNING SERVICES

In the **Services** panel (Alt + 8):

```
▶ Spring Boot Apps
  ├─ ✅ EurekaServerApplication (8761)
  ├─ ✅ ConfigServerApplication (8888)
  ├─ ✅ FighterServiceApplication (8001)
  ├─ ✅ FightServiceApplication (8002)
  ├─ ✅ TournamentServiceApplication (8003)
  ├─ ✅ StatisticsServiceApplication (8004)
  └─ ✅ ApiGatewayApplication (8765)

Each with status:
🟢 RUNNING
⏸️ STOPPED
🔴 FAILED
```

---

## 🎉 READY TO GO!

Now you have the complete Fight Club system running in IntelliJ:

✅ All services running
✅ Eureka shows all registered services
✅ API Gateway at 8765 working
✅ HTTP Client in IntelliJ for testing
✅ Logs available in real time

---

**Next steps:**

1. Check [QUICK_START.md](QUICK_START.md) for API examples
2. Create `.http` file and test all endpoints
3. See results in IntelliJ
4. Start by creating a fighter and simulating a fight!

Good luck! 🚀

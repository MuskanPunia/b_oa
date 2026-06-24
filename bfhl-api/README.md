# BFHL API – Bajaj Finserv Health Qualifier

## Quick Start (local)

```bash
# Build
mvn clean package

# Run
java -jar target/bfhl-api-0.0.1-SNAPSHOT.jar

# Test
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a","1","334","4","R","$"]}'
```

## Endpoints

| Method | Path          | Description              |
|--------|---------------|--------------------------|
| POST   | `/bfhl`       | Main data-processing API |
| GET    | `/bfhl/health`| Liveness probe           |

## Deploying to Render (free tier)

1. Push this repo to GitHub.
2. Go to https://render.com → **New → Web Service**.
3. Connect your GitHub repo.
4. Set:
   - **Build Command:** `mvn clean package -DskipTests`
   - **Start Command:** `java -jar target/bfhl-api-0.0.1-SNAPSHOT.jar`
   - **Environment:** Java 17
5. Click **Deploy**.
6. Your live URL will be `https://<service-name>.onrender.com/bfhl`

## Deploying to Railway

1. Install Railway CLI: `npm i -g @railway/cli`
2. `railway login && railway init && railway up`
3. Your URL: `https://<project>.railway.app/bfhl`

## ⚠️ Before Submitting – Personalise Your Details

Edit `BfhlServiceImpl.java` (lines 16-19):

```java
private static final String FULL_NAME   = "john_doe";    // your full name (lowercase, underscore)
private static final String DOB         = "17091999";    // your DOB ddmmyyyy
private static final String EMAIL       = "john@xyz.com";
private static final String ROLL_NUMBER = "ABCD123";     // your college roll number
```

The `user_id` in every response is automatically `<FULL_NAME>_<DOB>`.

## Sample Responses

### Example A
**Request:**
```json
{"data": ["a","1","334","4","R","$"]}
```
**Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334","4"],
  "alphabets": ["A","R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

### Example B
**Request:**
```json
{"data": ["2","a","y","4","&","-","*","5","92","b"]}
```
**Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["5"],
  "even_numbers": ["2","4","92"],
  "alphabets": ["A","Y","B"],
  "special_characters": ["&","-","*"],
  "sum": "103",
  "concat_string": "ByA"
}
```

### Example C
**Request:**
```json
{"data": ["A","ABCD","DOE"]}
```
**Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": [],
  "even_numbers": [],
  "alphabets": ["A","ABCD","DOE"],
  "special_characters": [],
  "sum": "0",
  "concat_string": "EoDdCbAa"
}
```

## Running Tests

```bash
mvn test
```

All 7 test cases cover:
- Examples A, B, C from the question paper
- Empty array edge case
- Only special characters
- Zero (even number edge case)
- Numbers returned as strings

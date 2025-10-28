# Midas Financial System (Simplified REST + H2 Version)

## 🧩 Overview
This is a simple Spring Boot 3.2.5 application that provides REST APIs
for managing financial transactions using an in-memory H2 database.

## ⚙️ How to Run
1. Open this folder in IntelliJ IDEA.
2. Wait for Maven dependencies to download.
3. Run the main class:
   ```
   src/main/java/com/midas/finance/MidasApplication.java
   ```
4. Test in browser or Postman:
   - GET all transactions → `http://localhost:8080/api/transactions`
   - POST a new transaction:
     ```json
     {
       "account": "acct-1",
       "amount": 250.5,
       "status": "RECEIVED"
     }
     ```
5. H2 Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
   - JDBC URL: `jdbc:h2:mem:midasdb`
   - User: `sa`

## ✅ Example Console Output
```
... Started MidasApplication ...
Hibernate: insert into transactions ...
```

## 📘 Notes
- Requires Java 17+
- No Kafka or Docker required
- Data resets each time you restart (in-memory DB)

\# Transaction Processing System - JPMorgan Chase Simulation



A microservices-based transaction processing system built with Spring Boot, Apache Kafka, and REST APIs. Part of the JPMorgan Chase Software Engineering Job Simulation.



\## 🚀 Features



\- \*\*Event-Driven Architecture\*\*: Real-time transaction processing using Apache Kafka

\- \*\*Transaction Validation\*\*: Business rule validation (balance checks, user verification, amount validation)

\- \*\*Database Persistence\*\*: JPA/Hibernate for transaction and user data management

\- \*\*External API Integration\*\*: REST client integration for incentive calculation

\- \*\*Balance Query API\*\*: RESTful endpoint for user balance retrieval

\- \*\*H2 In-Memory Database\*\*: Lightweight database for development and testing



\## 🛠️ Technologies Used



\- \*\*Java 17\*\*

\- \*\*Spring Boot 3.x\*\*

\- \*\*Apache Kafka\*\* - Message streaming

\- \*\*Spring Data JPA\*\* - Database access

\- \*\*Hibernate\*\* - ORM

\- \*\*H2 Database\*\* - In-memory database

\- \*\*Maven\*\* - Build tool

\- \*\*REST APIs\*\* - Service communication



\## 📋 Project Structure

```

forage-midas/

├── src/

│   ├── main/

│   │   ├── java/com/jpmc/midascore/

│   │   │   ├── controller/      # REST controllers

│   │   │   ├── entity/          # JPA entities

│   │   │   ├── foundation/      # DTOs and models

│   │   │   ├── repository/      # Data access layer

│   │   │   ├── service/         # Business logic

│   │   │   └── config/          # Configuration classes

│   │   └── resources/

│   │       └── application.properties

│   └── test/

├── services/                     # External services (Incentive API)

└── pom.xml

```



\## 🎯 Key Components



\### 1. Transaction Validation Service

\- Validates sender/recipient existence

\- Checks sufficient balance

\- Prevents self-transactions

\- Enforces positive transaction amounts



\### 2. Kafka Consumer

\- Listens to `trader-updates` topic

\- Processes transactions in real-time

\- Updates user balances atomically



\### 3. Incentive API Integration

\- Fetches dynamic incentive amounts

\- Applies bonus to transaction recipients

\- Handles API failures gracefully



\### 4. Balance Query API

\- \*\*GET\*\* `/balance?userId={id}`

\- Returns user balance as JSON

\- Handles non-existent users



\## 🚦 Getting Started



\### Prerequisites

\- Java 17+

\- Maven 3.6+

\- Port 33400 available

\- Port 8080 available (for Incentive API)



\### Installation



1\. Clone the repository

```bash

git clone https://github.com/YOUR\_USERNAME/jpmorgan-transaction-processing-system.git

cd jpmorgan-transaction-processing-system

```



2\. Build the project

```bash

mvn clean install

```



3\. Start the Incentive API (in separate terminal)

```bash

cd services

java -jar transaction-incentive-api.jar

```



4\. Run the application

```bash

mvn spring-boot:run

```



\### Running Tests

```bash

\# Run all tests

mvn test



\# Run specific test

mvn test -Dtest=TaskFiveTests

```



\## 📊 API Endpoints



\### Get User Balance

```

GET http://localhost:33400/balance?userId=9

```



\*\*Response:\*\*

```json

{

&nbsp; "userId": 9,

&nbsp; "balance": 3434.0002

}

```



\## 🏗️ Architecture

```

\[Kafka Producer] → \[trader-updates topic] → \[Midas Core Consumer]

&nbsp;                                                     ↓

&nbsp;                                           \[Transaction Service]

&nbsp;                                                     ↓

&nbsp;                                   \[Validation] → \[Incentive API Call]

&nbsp;                                                     ↓

&nbsp;                                   \[Database Update] → \[H2 Database]

&nbsp;                                                     ↑

&nbsp;                                           \[Balance Controller]

&nbsp;                                                     ↑

&nbsp;                                           \[REST API Client]

```



\## 📝 Tasks Completed



\- ✅ \*\*Task 1\*\*: Transaction validation logic

\- ✅ \*\*Task 2\*\*: Database persistence with JPA

\- ✅ \*\*Task 3\*\*: User balance updates

\- ✅ \*\*Task 4\*\*: External API integration (Incentive API)

\- ✅ \*\*Task 5\*\*: REST API for balance queries



\## 🎓 Learning Outcomes



\- Building microservices with Spring Boot

\- Event-driven architecture with Kafka

\- REST API design and integration

\- Database design with JPA/Hibernate

\- Transaction management and data consistency

\- Testing Spring Boot applications



\## 📄 License



This project was created as part of the JPMorgan Chase Software Engineering Job Simulation on Forage.



\## 🤝 Acknowledgments



\- JPMorgan Chase for the simulation opportunity

\- Forage platform for the learning experience



---



\*\*Portfolio Project\*\* | \[LinkedIn](your-linkedin-url) | \[GitHub](your-github-url)# Transaction Processing System - JPMorgan Chase Simulation



A microservices-based transaction processing system built with Spring Boot, Apache Kafka, and REST APIs. Part of the JPMorgan Chase Software Engineering Job Simulation.



\## 🚀 Features



\- \*\*Event-Driven Architecture\*\*: Real-time transaction processing using Apache Kafka

\- \*\*Transaction Validation\*\*: Business rule validation (balance checks, user verification, amount validation)

\- \*\*Database Persistence\*\*: JPA/Hibernate for transaction and user data management

\- \*\*External API Integration\*\*: REST client integration for incentive calculation

\- \*\*Balance Query API\*\*: RESTful endpoint for user balance retrieval

\- \*\*H2 In-Memory Database\*\*: Lightweight database for development and testing



\## 🛠️ Technologies Used



\- \*\*Java 17\*\*

\- \*\*Spring Boot 3.x\*\*

\- \*\*Apache Kafka\*\* - Message streaming

\- \*\*Spring Data JPA\*\* - Database access

\- \*\*Hibernate\*\* - ORM

\- \*\*H2 Database\*\* - In-memory database

\- \*\*Maven\*\* - Build tool

\- \*\*REST APIs\*\* - Service communication



\## 📋 Project Structure

```

forage-midas/

├── src/

│   ├── main/

│   │   ├── java/com/jpmc/midascore/

│   │   │   ├── controller/      # REST controllers

│   │   │   ├── entity/          # JPA entities

│   │   │   ├── foundation/      # DTOs and models

│   │   │   ├── repository/      # Data access layer

│   │   │   ├── service/         # Business logic

│   │   │   └── config/          # Configuration classes

│   │   └── resources/

│   │       └── application.properties

│   └── test/

├── services/                     # External services (Incentive API)

└── pom.xml

```



\## 🎯 Key Components



\### 1. Transaction Validation Service

\- Validates sender/recipient existence

\- Checks sufficient balance

\- Prevents self-transactions

\- Enforces positive transaction amounts



\### 2. Kafka Consumer

\- Listens to `trader-updates` topic

\- Processes transactions in real-time

\- Updates user balances atomically



\### 3. Incentive API Integration

\- Fetches dynamic incentive amounts

\- Applies bonus to transaction recipients

\- Handles API failures gracefully



\### 4. Balance Query API

\- \*\*GET\*\* `/balance?userId={id}`

\- Returns user balance as JSON

\- Handles non-existent users



\## 🚦 Getting Started



\### Prerequisites

\- Java 17+

\- Maven 3.6+

\- Port 33400 available

\- Port 8080 available (for Incentive API)



\### Installation



1\. Clone the repository

```bash

git clone https://github.com/YOUR\_USERNAME/jpmorgan-transaction-processing-system.git

cd jpmorgan-transaction-processing-system

```



2\. Build the project

```bash

mvn clean install

```



3\. Start the Incentive API (in separate terminal)

```bash

cd services

java -jar transaction-incentive-api.jar

```



4\. Run the application

```bash

mvn spring-boot:run

```



\### Running Tests

```bash

\# Run all tests

mvn test



\# Run specific test

mvn test -Dtest=TaskFiveTests

```



\## 📊 API Endpoints



\### Get User Balance

```

GET http://localhost:33400/balance?userId=9

```



\*\*Response:\*\*

```json

{

&nbsp; "userId": 9,

&nbsp; "balance": 3434.0002

}

```



\## 🏗️ Architecture

```

\[Kafka Producer] → \[trader-updates topic] → \[Midas Core Consumer]

&nbsp;                                                     ↓

&nbsp;                                           \[Transaction Service]

&nbsp;                                                     ↓

&nbsp;                                   \[Validation] → \[Incentive API Call]

&nbsp;                                                     ↓

&nbsp;                                   \[Database Update] → \[H2 Database]

&nbsp;                                                     ↑

&nbsp;                                           \[Balance Controller]

&nbsp;                                                     ↑

&nbsp;                                           \[REST API Client]

```



\## 📝 Tasks Completed



\- ✅ \*\*Task 1\*\*: Transaction validation logic

\- ✅ \*\*Task 2\*\*: Database persistence with JPA

\- ✅ \*\*Task 3\*\*: User balance updates

\- ✅ \*\*Task 4\*\*: External API integration (Incentive API)

\- ✅ \*\*Task 5\*\*: REST API for balance queries



\## 🎓 Learning Outcomes



\- Building microservices with Spring Boot

\- Event-driven architecture with Kafka

\- REST API design and integration

\- Database design with JPA/Hibernate

\- Transaction management and data consistency

\- Testing Spring Boot applications



\## 📄 License



This project was created as part of the JPMorgan Chase Software Engineering Job Simulation on Forage.



\## 🤝 Acknowledgments



\- JPMorgan Chase for the simulation opportunity

\- Forage platform for the learning experience



---



\*\*Portfolio Project\*\* | \[LinkedIn](your-linkedin-url) | \[GitHub](your-github-url)


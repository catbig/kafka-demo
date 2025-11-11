# 🏦 Real-Time Transaction Monitoring System

A **Confluent Kafka** demo project simulating a **banking transaction monitoring system**.  
It uses **Kafka Streams**, **KSQLDB**, and **Kafka Connect** to process, filter, and analyze transactions in real time.

---

## 🚀 Features

- **Python Producer**: streams random transaction data to Kafka.
- **Kafka Streams App (Java)**: filters suspicious transactions (> 1000 AED).
- **KSQLDB**: aggregates suspicious transactions per user.
- **Kafka Connect**: saves suspicious transactions to a local file sink.
- **Confluent Control Center**: monitors and manages Kafka cluster health.

---

## ⚙️ Tech Stack

| Category | Technology |
|-----------|-------------|
| Messaging & Streaming | Confluent Kafka |
| Stream Processing | Kafka Streams (Java 17) |
| Real-Time Analytics | KSQLDB |
| Integration | Kafka Connect |
| Monitoring | Confluent Control Center |
| Language | Java + Python |
| Containerization | Docker Compose |

---

## 🧠 Architecture Overview

```
[Python Transaction Producer]
          |
          v
     (transactions topic)
          |
          +--> [Kafka Streams Java App]
          |        - Filters suspicious transactions
          |        - Enriches data with customer info
          |
          v
     (suspicious_transactions topic)
          |

          +--> [KSQLDB Stream] → Aggregates totals per user in real time
          |
          +--> [Kafka Connect Sink]
                         |
                         v
                Writes to local file
```

---

## 📁 Project Structure

```
realtime-transaction-monitoring/
├── docker-compose.yml
├── README.md
├── producer/
│   └── producer.py
├── stream-app/
│   ├── pom.xml
│   └── src/main/java/com/example/stream/TransactionStreamApp.java
├── ksql/
│   └── ddl.sql
└── connect/
    └── sink-config.json
```

---


## 🧰 Prerequisites

- Docker
- Docker Compose
```
sudo curl -L "https://github.com/docker/compose/releases/download/v2.40.3/docker-compose-darwin-aarch64" -o /usr/local/bin/docker-compose
```
- Python 3.8+
- Java 17+
- Maven 3.8+

---

### 2. **Kafka Connect (File Sink Example)**

Post it with:

```bash
curl -X POST -H "Content-Type: application/json" \
  --data @sink-config.json \
  http://localhost:8083/connectors
```

---

### 3. **Monitoring**

* Access **Confluent Control Center** at [http://localhost:9021](http://localhost:9021)

  * Check throughput, consumer lag, and topic details.

---

## 🐳 Docker Compose Setup (minimal)

---

## 🚀 How to Run

### 1️⃣ Start Confluent Kafka Stack

Use Confluent Platform’s ready image:

```bash
curl -O https://raw.githubusercontent.com/confluentinc/cp-all-in-one/v7.9.4/cp-all-in-one-community/docker-compose.yml
docker compose up -d
````

This launches:

* Kafka Broker
* Schema Registry
* Kafka Connect
* KSQLDB Server
* Control Center ([http://localhost:9021](http://localhost:9021))

---

### 2️⃣ Start the Transaction Producer

```bash
cd producer
python3 producer/producer.py
```

It will generate random transactions and push them to the `transactions` topic.

---

### 3️⃣ Run Kafka Streams App

```bash
cd stream-app
mvn clean package
java -jar target/transaction-monitor.jar
```

This app filters and forwards transactions > 1000 AED to the `suspicious_transactions` topic.

---

### 4️⃣ Run KSQLDB Queries

```bash
docker exec -it ksqldb-cli ksql http://ksqldb-server:8088
```

Then execute:

```sql
RUN SCRIPT '/ksql/ddl.sql';
```

---

### 5️⃣ Add Kafka Connect Sink

```bash
curl -X POST -H "Content-Type: application/json" \
  --data @connect/sink-config.json \
  http://localhost:8083/connectors
```

Suspicious transactions will now be written to:

```
/tmp/suspicious_transactions.txt
```

---

## 📊 Monitoring

Visit **Confluent Control Center** at
👉 [http://localhost:9021](http://localhost:9021)

You can visualize:

* Topic throughput
* Consumer lag
* Broker health
* Connector status

---

## ✅ Deliverables

| Component               | File                        |
| ----------------------- | --------------------------- |
| Kafka Producer (Python) | `producer.py`               |
| Kafka Streams (Java)    | `TransactionStreamApp.java` |
| KSQL Script             | `ddl.sql`                  |
| Kafka Connect Config    | `sink-config.json`          |
| Docker Compose          | `docker-compose.yml`        |

---

## 📚 References

* [Confluent Platform Quickstart](https://docs.confluent.io/platform/current/quickstart)
* [Kafka Streams Developer Guide](https://kafka.apache.org/documentation/streams/)
* [KSQLDB Docs](https://ksqldb.io/)

---

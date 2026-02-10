    # 🌡️ IoT Manager

> A full-stack IoT entry-level project based on Spring Boot + MQTT + MySQL. It implements device data reporting, backend real-time reception, persistent storage, and a Web dashboard.

## 📸 Project Preview

- **Real-time Dashboard**: The web page refreshes every 3 seconds to display the latest sensor data.
- **Data Flow**: Simulated Device (MQTTX) -> EMQX Broker -> Spring Boot -> MySQL -> Browser.

## 🛠️ Tech Stack

- **Backend**: Java 17, Spring Boot 3.x
- **Protocol**: MQTT (using Eclipse Paho Client)
- **Database**: MySQL 8.0 (Dockerized)
- **Middleware**: EMQX (MQTT Broker, Dockerized)
- **Persistence**: Spring Data JPA
- **Frontend**: Native HTML + JavaScript (Fetch API)

## 🚀 Quick Start

### 1. Prerequisites
Ensure you have **Docker** and **Java 17+** installed.

### 2. Start Infrastructure (Docker)
Run the following commands to start the MQTT Broker and Database:

```bash
# 1. Start EMQX (MQTT Broker)
docker run -d --name emqx -p 1883:1883 -p 18083:18083 emqx/emqx:5.0.20

# 2. Start MySQL
docker run -d --name mysql-iot -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root mysql:8.0
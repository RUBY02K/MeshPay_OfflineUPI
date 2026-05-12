# MESHPAY OFFLINE UPI

MeshPay Network is a Spring Boot based simulation project that demonstrates how offline transactions can be propagated across nearby devices using mesh communication principles.

The project simulates delayed transaction settlement in low-connectivity environments where direct internet access may not be available. Devices exchange encrypted transaction packets using a gossip-style forwarding mechanism until a bridge node with internet access synchronizes the transaction with the backend server.

The application also demonstrates concepts such as encrypted packet transfer, duplicate transaction prevention, delayed synchronization, and mesh-based communication flow.

---

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Thymeleaf
- H2 Database
- Maven
- RSA + AES Encryption

---

## Key Functionalities

The system demonstrates the following functionalities:

1. Secure encrypted transaction packet transfer between devices.
2. Offline packet propagation using a mesh-style gossip communication model.
3. Duplicate transaction prevention using idempotency checks.
4. Delayed transaction synchronization through bridge nodes with internet connectivity.
5. Transaction settlement and ledger update after backend synchronization.

---

## How to Run

### Prerequisites

- JDK 17 or newer
- Maven (or Maven Wrapper)

### Run on Windows

```cmd
mvnw.cmd spring-boot:run
```

### Run on Linux / Mac

```bash
./mvnw spring-boot:run
```

---

## Open Dashboard

After the server starts, open:

```txt
http://localhost:8080
```

You will see the MeshPay dashboard where transactions and mesh communication can be simulated.

---

## Demo Flow

### Step 1: Create Payment

The sender creates a transaction packet containing:
- sender VPA
- receiver VPA
- amount
- timestamp
- nonce

The packet is encrypted and injected into the mesh network.

---

### Step 2: Gossip Transfer

Devices exchange packets with nearby nodes using a gossip-style forwarding mechanism.

Each device can:
- store packets temporarily
- forward packets
- simulate offline communication

---

### Step 3: Bridge Synchronization

A bridge node with internet connectivity uploads packets to the backend.

The backend:
- verifies packets
- checks duplicates
- decrypts transaction data
- updates balances
- stores transaction history

---

## Project Architecture

```text
Sender Device
      ↓
Encrypted Packet
      ↓
Mesh Devices
      ↓
Bridge Node
      ↓
Spring Boot Backend
      ↓
Transaction Settlement
```

---

## Important Concepts Used

### Mesh Communication

Devices communicate directly with nearby devices instead of depending completely on internet connectivity.

### Gossip Protocol

Packets are forwarded from one node to another until they eventually reach a bridge node.

### Idempotency

Duplicate packets are detected and ignored to avoid multiple settlements for the same transaction.

### Hybrid Encryption

RSA and AES encryption are used for secure packet transmission.

---

## Main Components

### Backend Services

- `DemoService.java`
- `MeshSimulatorService.java`
- `BridgeIngestionService.java`
- `SettlementService.java`
- `IdempotencyService.java`

### UI

- `dashboard.html`

### Database

- H2 in-memory database

---

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/` | Dashboard UI |
| GET | `/api/accounts` | Account balances |
| GET | `/api/transactions` | Transaction history |
| GET | `/api/mesh/state` | Current mesh state |
| POST | `/api/demo/send` | Inject transaction packet |
| POST | `/api/mesh/gossip` | Run gossip transfer |
| POST | `/api/mesh/flush` | Synchronize bridge packets |
| POST | `/api/mesh/reset` | Reset mesh network |

---

## Project Limitations

- Transactions are not settled instantly.
- Real Bluetooth communication is not implemented.
- Offline double-spending scenarios are possible in simulation.
- Mesh communication is software simulated.
- H2 database is used only for demo purposes.

---

## Future Improvements

- Real Bluetooth Low Energy (BLE) communication
- Android device integration
- Redis-based distributed idempotency
- Improved packet routing algorithms
- Real-time device discovery
- Better network simulation

---

## Learning Outcomes

This project helped in understanding:

- Spring Boot backend development
- Distributed systems concepts
- Gossip protocol communication
- Idempotent transaction handling
- Hybrid encryption techniques
- Delayed transaction settlement systems

---

## License

This project is intended for educational and learning purposes.
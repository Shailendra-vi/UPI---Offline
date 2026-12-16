# UPI Offline

UPI Offline is a Spring Boot demo of an offline-first payment flow. It models payment instructions as encrypted packets that can move between simulated phones without internet access, then reach a connected bridge and be validated and settled by the server.

This repository is a local/demo simulator. It is not connected to a bank, NPCI, or a real UPI payment network.

## How it works

1. A sender creates a payment instruction containing the payer VPA, payee VPA, amount, a PIN hash, a nonce, and a signing timestamp.
2. The demo encrypts the instruction using a one-time AES-256-GCM key. It encrypts that AES key with the server's 2048-bit RSA public key using OAEP with SHA-256, then packages the encrypted data as a mesh packet.
3. The packet is placed on a simulated phone. A gossip round copies packets to other devices and decreases the TTL on each copy.
4. An internet-connected bridge submits its packets to the server. The server hashes each ciphertext for duplicate detection, decrypts it, checks its age, and attempts settlement.
5. A successful settlement debits the sender and credits the receiver. Insufficient funds create a rejected transaction instead.

The browser dashboard is served from `/`. It provides payment simulation, account management, mesh controls, direct bridge ingestion, transaction history, and descriptions of the API routes.

## Technology

- Java 25
- Spring Boot 4.2
- Spring MVC and Spring Data JPA
- H2 in-memory database
- Maven Wrapper
- Static HTML, CSS, and JavaScript dashboard

## Run locally

Install a Java 25 JDK, then run the application from the repository root:

**Windows PowerShell**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS / Linux**

```sh
./mvnw spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). The default server port is `8080`. When running the app directly, you can override it with Spring Boot's `--server.port` option; the Docker image uses the `PORT` environment variable.

The app seeds four demo accounts when the database is empty:

| VPA | Name | Starting balance |
| --- | --- | ---: |
| `alice@demo` | Alice | ₹5,000.00 |
| `bob@demo` | Bob | ₹1,000.00 |
| `carol@demo` | Carol | ₹2,500.00 |
| `dave@demo` | Dave | ₹500.00 |

Use the dashboard to create a packet, run one or more gossip rounds to move it to the bridge, and flush the bridge to attempt settlement. You can also add accounts from the dashboard or with the API.

### Run tests

```powershell
.\mvnw.cmd test
```

On macOS / Linux, use `./mvnw test`. The test suite includes an application-context startup test.

## API

All routes are served by the same application origin. JSON endpoints use JSON request/response bodies unless indicated.

| Method | Path | Purpose |
| --- | --- | --- |
| `GET` | `/server-key` | Returns the Base64 RSA public key and encryption metadata. |
| `POST` | `/demo/send` | Creates and injects an encrypted packet. JSON fields: `senderVpa`, `receiverVpa`, `amount`, `pin`, and optional `ttl`, `startDevice`. |
| `GET` | `/mesh/state` | Returns simulated device state, packet counts, and the idempotency-cache size. |
| `POST` | `/mesh/gossip` | Runs one peer-to-peer packet propagation round. |
| `POST` | `/mesh/flush` | Submits packets on internet-connected devices to bridge ingestion. |
| `POST` | `/mesh/reset` | Clears mesh packets and the in-memory idempotency cache. It does not delete accounts or transactions. |
| `POST` | `/bridge/ingest` | Ingests a `MeshPacket` JSON body. Optional headers: `X-Bridge-Node-Id` and `X-Hop-Count`. |
| `GET` | `/transactions` | Returns the most recent 20 transactions. |
| `POST` | `/signup` | Creates an account using form fields `vpa`, `accountHolderName`, and `balance`. |
| `GET` | `/accounts` | Lists all accounts and current balances. |
| `GET` | `/account/{vpa}` | Returns one account. |
| `PUT` | `/account/{vpa}/update` | Updates an account using form fields `accountHolderName` and `balance`. |
| `DELETE` | `/account/{vpa}/delete` | Deletes the account for the given VPA. |

For example, create a payment packet:

```sh
curl -X POST http://localhost:8080/demo/send \
  -H "Content-Type: application/json" \
  -d '{
    "senderVpa": "alice@demo",
    "receiverVpa": "bob@demo",
    "amount": 125.50,
    "pin": "demo-only",
    "ttl": 5,
    "startDevice": "phone-alice"
  }'
```

## Run with Docker

The root `Dockerfile` builds the application with Java 25 and runs the packaged JAR on a Java 25 runtime image. From the repository root:

```sh
docker build -t upi-offline .
docker run --rm -p 8080:8080 upi-offline
```

Open [http://localhost:8080](http://localhost:8080). To use a different host port, for example `8090`, run `docker run --rm -p 8090:8080 upi-offline`.

The container reads `PORT` and binds Spring Boot to that port. For example:

```sh
docker run --rm -e PORT=8090 -p 8090:8090 upi-offline
```

### Runtime data and key behavior

- H2 is configured as an in-memory database and Hibernate uses `create-drop`. Accounts and transaction history are lost when the process restarts.
- The simulated mesh and duplicate-detection cache are held in memory and also reset on restart.
- The RSA key pair is generated at application startup. Packets encrypted with a previous instance's public key cannot be decrypted after a restart.
- For persistent use, configure a persistent database and externalize key management. This demo does not include that production setup.

## Important limitations

- This is a simulator, not a payment processor. Do not enter real payment credentials, real PINs, or sensitive customer data.
- The PIN is SHA-256 hashed in the demo service; it is not a production PIN verification or key-derivation design.
- The generated server key and the idempotency cache are ephemeral. The in-memory duplicate cache is not suitable for enforcing idempotency across multiple instances or restarts.
- There is no authentication or authorization on the demo endpoints. Do not expose this service as a real financial service.

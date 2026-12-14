# 💵 Portfolio Consolidator

A full-stack application to consolidate investments spread across different banks into a single view. Users create wallets for each bank and register their holdings in them.

> 🚧 **Work in progress.** The wallet API and the first version of the wallet page are done; more features are on the way.

---

## ✨ Features

- [x] Create, list, update and delete wallets (REST API)
- [x] Wallets tied to a bank (Inter, Itaú, Nubank)
- [x] Wallet page with holdings per wallet
- [x] Front-end connected to the API with React Query

## 🏛️ Architecture

The back-end follows **Clean Architecture**, split into `api`, `application`, `domain` and `infrastructure` layers:

```mermaid
flowchart LR
    Web["portfolio-web<br/>(React + React Query)"] -->|HTTP /wallets| Controller
    subgraph Backend["consolidator (Spring Boot)"]
        Controller["api<br/>controller · dto · mapper"] --> Service["application<br/>service"]
        Service --> Domain["domain<br/>model · repository"]
        Infra["infrastructure<br/>JPA entity · repository"] --> Domain
    end
    Infra --> DB[(PostgreSQL)]
```

## 📂 Project Structure

```
portfolio-consolidator/
├── back-end/consolidator/
│   └── src/main/java/com/vitorlougon/consolidator/portfolio/
│       ├── api/              # Controllers, DTOs and mappers
│       ├── application/      # Services and application DTOs
│       ├── domain/           # Domain models and repository contracts
│       ├── infrastructure/   # JPA entities and repository implementations
│       └── config/           # CORS configuration
└── front-end/portfolio-web/
    └── src/
        ├── api/          # Axios client and wallet requests
        ├── components/   # WalletCard, WalletForm, HoldingForm
        ├── hooks/        # React Query hooks
        ├── pages/        # Wallet page
        └── types/        # Wallet and Holding models
```

## 🔌 Endpoints

| Method | Route | Description |
| --- | --- | --- |
| `GET` | `/wallets` | List all wallets |
| `GET` | `/wallets/{id}` | Find a wallet by id |
| `POST` | `/wallets` | Create a wallet |
| `PUT` | `/wallets/{id}` | Update a wallet |
| `DELETE` | `/wallets/{id}` | Delete a wallet |

## 🛠️ Tech Stack

**Back-end:** Java 25 ☕ · Spring Boot 4 🌱 · Spring Data JPA · PostgreSQL 🐘 · Lombok

**Front-end:** React ⚛️ · TypeScript 🔷 · Vite ⚡ · TanStack React Query · Axios

## 🚀 Running Locally

**Back-end** — create a PostgreSQL database named `portfolio`, set the environment variables used in `application.properties` and run:

```sh
export POSTGRE_USERNAME=your-username
export POSTGRES_PASSWORD=your-password

cd back-end/consolidator
./mvnw spring-boot:run
```

**Front-end:**

```sh
cd front-end/portfolio-web
npm install
npm run dev
```

The front-end expects the API at `http://localhost:8080`.

---

## 📜 License

This project is licensed under the **MIT License**.

Made with ❤️ and **Java** and **React** by [VitorLougon](https://github.com/LougonVitor)! 🚀

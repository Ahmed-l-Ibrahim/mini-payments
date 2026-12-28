# Safe Payments API

![Tests](https://github.com/Ahmed-l-Ibrahim/safe-payments-api/actions/workflows/tests.yml/badge.svg)

A small payments API built with Java, Spring Boot and PostgreSQL. You can open accounts, deposit money and send it to someone else.

## Features

- **No double charges:** every transfer needs an idempotency key, so sending the same payment twice only moves the money once.
- **Safe with simultaneous payments:** accounts are locked during a transfer, so two payments can't spend the same money.
- **All or nothing:** if any part of a transfer fails, the whole transfer is undone.
- **Suspicious payments:** transfers of $1,000 or more are flagged for review.
- **Exact amounts:** money is stored in cents to avoid rounding errors.

## API

| Request | What it does |
|---|---|
| `POST /accounts?owner=Ahmed` | Opens an account and returns its ID |
| `GET /accounts/{id}` | Shows an account |
| `POST /accounts/{id}/deposit?cents=1000` | Adds money |
| `POST /transfers?from=1&to=2&cents=300` | Sends money (needs an `Idempotency-Key` header) |
| `GET /transfers/flagged` | Lists suspicious transfers |

Errors use `400` for bad input, `404` for a missing account and `409` when there isn't enough money.

## Run it

You need Java 21 and PostgreSQL.

```bash
sudo -u postgres psql -c "CREATE USER payments WITH PASSWORD 'choose-a-password';"
sudo -u postgres createdb -O payments payments
export DB_PASSWORD=choose-a-password
./mvnw spring-boot:run
```

Then try it:

```bash
curl -X POST "localhost:8080/accounts?owner=Ahmed"
curl -X POST "localhost:8080/accounts?owner=Sara"
curl -X POST "localhost:8080/accounts/1/deposit?cents=1000"
curl -X POST -H "Idempotency-Key: pay-1" "localhost:8080/transfers?from=1&to=2&cents=300"
```

## Tests

```bash
./mvnw test
```

The most interesting one is `RaceConditionTest`. It sends 10 payments at the same moment from an account that can only afford one. Before I added locking, all 10 went through. Now only one does.
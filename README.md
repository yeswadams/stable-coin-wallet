# Stablecoin Wallet for Android

A non-custodial stablecoin wallet experience for Android, beginning with a focused wallet MVP on Base. The project is being developed as a native Android application using Kotlin, Jetpack Compose, and Material 3.

The initial milestone focuses on the wallet experience: viewing a wallet, understanding supported assets and balances, receiving stablecoins, reviewing transaction activity, and preparing the foundation for sending stablecoins.

## Project status

**Current phase:** Phase 1 — Stablecoin Wallet

**Current implementation focus:** Android frontend and contract-first API development.

The API contract and local mock server are intended to unblock frontend development before the production backend is implemented. Responses from the mock server are sample data and must not be treated as live balances or transaction records.

## Product principles

- **Non-custodial by design:** users control their wallet keys. The application backend must never request, store, or expose seed phrases or private keys.
- **Blockchain as the source of truth:** token ownership and balances are ultimately determined by on-chain state. API portfolio data is an indexed snapshot and may be delayed.
- **Explicit network and token identity:** assets are identified by chain ID and token contract address, not by token symbol alone.
- **Financial precision:** monetary quantities are represented as decimal strings or raw integer token units. Binary floating-point values must not be used for financial calculations.
- **Security before convenience:** wallet creation, key storage, signing, and transaction submission must rely on a reviewed wallet implementation. Cryptographic key management must not be implemented from scratch.
- **Incremental delivery:** the first release is a stablecoin wallet. Fiat on-ramp/off-ramp, mobile-money payments, and yield are outside the initial scope.

## Initial scope

### Included

- Native Android application foundation.
- Wallet overview and wallet address presentation.
- Supported network and asset discovery.
- Stablecoin balance and portfolio presentation.
- Receive flow, including address and QR presentation.
- Transaction activity list and transaction detail.
- API contract and mock API integration.
- Clear loading, empty, error, and stale-data states.

### Not included in Phase 1

- M-Pesa or Airtel Money deposits and withdrawals.
- Fiat conversion, payment-provider integrations, or merchant payments.
- Yield products, staking, lending, or automated investment.
- Backend custody or server-side transaction signing.
- Production wallet key generation and recovery until the wallet implementation has been selected and reviewed.

## Technology direction

| Area | Technology |
| --- | --- |
| Android language | Kotlin |
| UI | Jetpack Compose |
| Design system | Material 3 |
| Architecture | MVVM with unidirectional data flow |
| Navigation | Android Navigation for Compose |
| Networking | Retrofit and OkHttp |
| Serialization | Kotlin Serialization |
| Local persistence | Room and DataStore, introduced when required |
| Dependency injection | Hilt, introduced with the application foundation |
| Blockchain target | Base |
| API contract | OpenAPI 3.1 |
| Local API mocking | Stoplight Prism |

The exact library versions should be managed centrally through the Gradle version catalog and kept compatible with the Android Gradle Plugin and Kotlin versions used by the project.

## Repository structure

The Android source structure may evolve as the application grows. The intended separation of responsibilities is:

```text
stablecoin-wallet/
├── app/
│   └── src/
├── core/
│   ├── common/
│   ├── designsystem/
│   ├── navigation/
│   └── network/
├── domain/
│   ├── model/
│   ├── repository/
│   └── usecase/
├── feature/
│   ├── home/
│   ├── wallet/
│   ├── receive/
│   ├── transactions/
│   └── profile/
├── api-contract/
│   └── openapi.yaml
├── docs/
└── README.md
```

This is a target structure, not a requirement to create every Gradle module immediately. Start with a small number of modules and extract boundaries when there is a clear reason.

## API contract

The OpenAPI specification is located at:

```text
api-contract/openapi.yaml
```

It defines the initial read API used by the Android application:

| Resource | Endpoint | Purpose |
| --- | --- | --- |
| Health | `GET /health` | Check API availability |
| Current user | `GET /api/v1/me` | Retrieve the authenticated user |
| Wallets | `GET /api/v1/wallets` | List linked public wallet addresses |
| Wallet | `GET /api/v1/wallets/{walletId}` | Retrieve wallet details |
| Networks | `GET /api/v1/networks` | List supported blockchain networks |
| Assets | `GET /api/v1/assets` | List supported token assets |
| Portfolio | `GET /api/v1/portfolio` | Retrieve an indexed balance snapshot |
| Transactions | `GET /api/v1/transactions` | List indexed wallet activity |
| Transaction | `GET /api/v1/transactions/{transactionId}` | Retrieve transaction details |

All application endpoints use bearer-token authentication in the contract. The health endpoint is public.

### Important API boundaries

This API is deliberately read-oriented. It does not expose endpoints for private-key management, signing, or submitting raw transactions.

For a non-custodial send flow, the Android application will eventually prepare and sign a transaction using the selected wallet implementation, then submit it to the relevant blockchain network. The backend can independently index the resulting transaction and expose its status through the activity endpoints.

Portfolio and activity responses are indexed data. They may lag behind the latest blockchain state and should include synchronization timestamps. The client should not present an indexed snapshot as guaranteed real-time chain state.

### Asset identity

A token must be identified using its network, chain ID, and contract address. The initial Base mainnet USDC configuration is:

| Property | Value |
| --- | --- |
| Network | Base |
| Chain ID | `8453` |
| Asset | USD Coin |
| Symbol | `USDC` |
| Contract | `0x833589fCD6eDb6E08f4c7C32D4f71b54bdA02913` |
| Decimals | `6` |

Do not enable another token merely because it uses a familiar symbol. Verify the official deployment, contract address, network, and asset support before adding it.

## Running the mock API

The project uses Stoplight Prism to serve mock responses from the OpenAPI document.

### Prerequisites

- Node.js 20 or later.
- pnpm, npm, or another Node.js package manager.
- The OpenAPI document at `api-contract/openapi.yaml`.

### Start Prism with npx

From the repository root:

```bash
npx @stoplight/prism-cli mock api-contract/openapi.yaml --host 0.0.0.0 --port 4010
```

The mock API will be available at:

```text
http://localhost:4010
```

Check the health endpoint:

```bash
curl http://localhost:4010/health
```

Example requests:

```bash
curl http://localhost:4010/api/v1/networks \
  -H "Authorization: Bearer mock-access-token"

curl "http://localhost:4010/api/v1/assets?networkId=base" \
  -H "Authorization: Bearer mock-access-token"

curl "http://localhost:4010/api/v1/portfolio?walletId=wal_01JEXAMPLE8A4K2" \
  -H "Authorization: Bearer mock-access-token"

curl "http://localhost:4010/api/v1/transactions?walletId=wal_01JEXAMPLE8A4K2&limit=20" \
  -H "Authorization: Bearer mock-access-token"
```

Prism generates mock responses from the OpenAPI specification. Depending on the selected mock mode and request, generated values may differ from the examples in the contract. Treat the mock server as a development aid, not as a business-logic implementation or a source of realistic blockchain state.

### Validate the OpenAPI document

A basic validation can be run with an OpenAPI-compatible validator. For example:

```bash
npx @stoplight/spectral-cli lint api-contract/openapi.yaml
```

Add a project-specific Spectral ruleset before making lint output a CI quality gate. The ruleset should reflect the API conventions adopted by the project.

## Android development

Open the Android project in Android Studio and run the `app` configuration on an emulator or physical Android device.

For local development, configure the API base URL for the device being used:

- Android emulator: `http://10.0.2.2:4010/`
- Physical Android device: use the development machine's LAN IP address, with the device and machine on the same network.
- Production: use the deployed HTTPS API URL.

The Android emulator's `localhost` refers to the emulator itself, not the development host machine. The `10.0.2.2` address is the standard emulator alias for the host loopback interface.

If cleartext HTTP is used for local development, configure it only for the debug build. Do not enable cleartext traffic in production.

## Architecture guidelines

The UI should be state-driven. A screen renders from observable UI state exposed by its ViewModel, rather than directly owning networking or business logic.

A typical request flow is:

```text
Compose Screen
     |
     v
ViewModel
     |
     v
Use Case (when business logic warrants one)
     |
     v
Repository Interface
     |
     v
Repository Implementation
     |
     v
API Service / Local Data Source
```

Keep these responsibilities separate:

- **Compose screens:** render state and forward user actions.
- **ViewModels:** coordinate screen state and user events.
- **Repositories:** provide a stable data boundary between the domain and data sources.
- **Network data sources:** call API endpoints and map transport responses.
- **Domain models:** represent concepts used by application logic without depending on Retrofit response classes.
- **Design system:** centralize typography, colors, shapes, spacing, and reusable UI components.

Do not introduce abstractions without a concrete need. The objective is clear boundaries and testable behavior, not unnecessary layers.

## Security and financial correctness

- Never log, transmit, or persist seed phrases or private keys in application logs, analytics, crash reports, or backend services.
- Do not implement cryptographic key generation, key derivation, or transaction signing from scratch.
- Do not assume a transaction is complete because the wallet submitted it. Distinguish submission, pending, confirmation, failure, and dropped states.
- Verify transaction receipts and chain identity. Do not trust client-provided transaction status as authoritative.
- Use exact decimal or integer arithmetic for token amounts. Do not use `Float` or `Double` for balances or transfer values.
- Validate destination addresses and selected network before preparing a transaction.
- Keep testnet and mainnet configuration clearly separated.
- Do not expose provider secrets or privileged RPC credentials in the Android application.
- Make stale or unavailable portfolio data visible to the user rather than silently presenting it as current.

## Development milestones

1. **Foundation:** project configuration, theme, navigation, app structure, networking setup, and API models.
2. **Wallet overview:** wallet address, portfolio summary, supported asset balances, and loading/error states.
3. **Receive:** address display, copy action, QR code, and clear network information.
4. **Activity:** transaction list, transaction detail, status presentation, and explorer links.
5. **Send preparation:** recipient input, amount entry, validation, fee presentation, and confirmation UI. Real signing and broadcasting remain gated on wallet SDK selection and security review.
6. **Quality:** unit tests, ViewModel tests, UI tests, accessibility checks, and API contract validation.

## Disclaimer

This repository is a software development project. Mock balances, token prices, addresses, and transactions are illustrative only. They do not represent real funds or financial advice. Production use requires security review, wallet implementation review, operational monitoring, and appropriate legal and regulatory assessment for the jurisdictions in which the product operates.

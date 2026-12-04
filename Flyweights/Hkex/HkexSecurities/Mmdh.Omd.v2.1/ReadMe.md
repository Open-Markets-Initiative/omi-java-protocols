# Hong Kong Exchanges and Clearing Orion Market Data Cash Mainland Market Data Hub Omd v2.1

Generated Java Flyweights parser for Hkex Orion Market Data Cash Mainland Market Data Hub Omd v2.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Hkex Securities Market](..).

## Usage

Gradle project `:flyweights-hkex-hkexsecurities-mmdh-omd-v2-1` builds package `omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`. A message ending in a repeating group carries its least length as `MINIMUM_BYTE_LENGTH`, marked `+` below, and reads its entries through a list of entry flyweights in `groups`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOddLotOrderMessage` | `messages.application` |  | 24 |
| `AggregateOrderBookUpdateMessage` | `messages.application` |  | 8+ |
| `BrokerQueueMessage` | `messages.application` |  | 8+ |
| `ClosingPriceMessage` | `messages.application` |  | 12 |
| `CurrencyRateMessage` | `messages.application` |  | 12 |
| `DeleteOddLotOrderMessage` | `messages.application` |  | 16 |
| `IndexDataMessage` | `messages.application` |  | 108 |
| `IndexDefinitionMessage` | `messages.application` |  | 16 |
| `IndicativeEquilibriumPriceMessage` | `messages.application` |  | 16 |
| `LiquidityProviderMessage` | `messages.application` |  | 6+ |
| `LogonResponseMessage` | `messages.application` |  | 4 |
| `LogoutMessage` | `messages.application` |  | 4 |
| `MarketDefinitionMessage` | `messages.application` |  | 36 |
| `MarketTurnoverMessage` | `messages.application` |  | 16 |
| `NominalPriceMessage` | `messages.application` |  | 8 |
| `OrderImbalanceMessage` | `messages.application` |  | 16 |
| `ReferencePriceMessage` | `messages.application` |  | 16 |
| `RefreshCompleteMessage` | `messages.application` |  | 4 |
| `RefreshResponseMessage` | `messages.application` |  | 4 |
| `SecurityStatusMessage` | `messages.application` |  | 8 |
| `StatisticsMessage` | `messages.application` |  | 48 |
| `StockConnectDailyQuotaBalanceMessage` | `messages.application` |  | 20 |
| `StockConnectMarketTurnoverMessage` | `messages.application` |  | 28 |
| `TradeTickerMessage` | `messages.application` |  | 32 |
| `TradingSessionStatusMessage` | `messages.application` |  | 28 |
| `VcmTriggerMessage` | `messages.application` |  | 32 |
| `YieldMessage` | `messages.application` |  | 8 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Logon Message: 'Client Public Key' is a Struct field, which Flyweights does not read yet
- News Message: its layout is not one the Classes target can lay out either
- Security Definition Message: 'Security Name Gccs' is a Utf16String field, which Flyweights does not read yet
- Send Key Message: 'Prime' is a Struct field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-hkex-hkexsecurities-mmdh-omd-v2-1:build
```


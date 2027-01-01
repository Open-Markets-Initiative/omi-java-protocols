# Nextrade Nextrade Stock Market Data 5 Level NxtBinary v2.12

Generated Java Flyweights parser for Nextrade Nextrade Stock Market Data 5 Level NxtBinary v2.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nextrade](..).

## Usage

Gradle project `:flyweights-nextrade-nextrade-stock5level-nxtbinary-v2-12` builds package `omi.flyweights.nextrade.nextrade.stock5level.nxtbinary.v2_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `ClosingPriceTradingQuoteMessage` | `messages.application` |  | 42 |
| `IssueClosingMessage` | `messages.application` |  | 83 |
| `MarketOperationTsMessage` | `messages.application` |  | 59 |
| `MarketOperationTsPlusQuote5LevelMessage` | `messages.application` |  | 275 |
| `PollingDataMessage` | `messages.application` |  | 8 |
| `SecuritiesQuote5LevelMessage` | `messages.application` |  | 256 |
| `TriggeringRemovingViMessage` | `messages.application` |  | 89 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Securities Order Filled Message: 'Accumulated Trading Value' is a Float field, which Flyweights does not read yet
- Securities Order Filled Plus Quote 5 Level Message: 'Accumulated Trading Value' is a Float field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nextrade-nextrade-stock5level-nxtbinary-v2-12:build
```


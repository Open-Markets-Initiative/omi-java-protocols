# Open Markets Initiative Example Sbe v2

Generated Java Flyweights parser for Omi Example Sbe v2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Sbe](..).

## Usage

Gradle project `:flyweights-omi-sbe-example-sbe-v2` builds package `omi.flyweights.omi.sbe.example.sbe.v2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BookOrderMessage` | `messages.application` |  | 76 |
| `BookTopMessage` | `messages.application` |  | 170 |
| `BookTradeMessage` | `messages.application` |  | 158 |
| `EquityNbboQuoteMessage` | `messages.application` |  | 60 |
| `EquityTradeMessage` | `messages.application` |  | 152 |
| `IndexValueMessage` | `messages.application` |  | 73 |
| `MarketStateMessage` | `messages.application` |  | 13 |
| `OpraAdministrativeMessage` | `messages.application` |  | 14 |
| `OpraControlMessage` | `messages.application` |  | 9 |
| `OpraEndOfDaySummaryMessage` | `messages.application` |  | 134 |
| `OpraLastSaleMessage` | `messages.application` |  | 111 |
| `OpraNbboQuoteMessage` | `messages.application` |  | 134 |
| `OpraOpenInterestMessage` | `messages.application` |  | 66 |
| `OpraUnderlyingValueMessage` | `messages.application` |  | 57 |
| `OrderMessage` | `messages.application` |  | 75 |
| `SecurityGroupStatusMessage` | `messages.application` |  | 23 |
| `SymbolUniverseMessage` | `messages.application` |  | 49 |
| `TradingDayMessage` | `messages.application` |  | 25 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Instrument Definition Message: 'Instrument Definition Message No Legs Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-omi-sbe-example-sbe-v2:build
```


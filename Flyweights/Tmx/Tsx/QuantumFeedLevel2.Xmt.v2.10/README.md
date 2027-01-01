# TMX Group Quantum Feed Level 2 Xmt v2.10

Generated Java Flyweights parser for Tmx Quantum Feed Level 2 Xmt v2.10.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Toronto Stock Exchange](..).

## Usage

Gradle project `:flyweights-tmx-tsx-quantumfeedlevel2-xmt-v2-10` builds package `omi.flyweights.tmx.tsx.quantumfeedlevel2.xmt.v2_10`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AssignCopNoOrdersMessage` | `messages.application` | `'B'` | 25 |
| `MarketStateUpdateMessage` | `messages.application` | `'E'` | 10 |
| `MocImbalanceMessage` | `messages.application` | `'F'` | 30 |
| `OrderBookMessage` | `messages.application` | `'G'` | 40 |
| `OrderBookTermsMessage` | `messages.application` | `'j'` | 46 |
| `OrderBookedMessage` | `messages.application` | `'P'` | 48 |
| `OrderBookedTermsMessage` | `messages.application` | `'m'` | 54 |
| `OrderCancelledMessage` | `messages.application` | `'Q'` | 28 |
| `OrderCancelledTermsMessage` | `messages.application` | `'n'` | 28 |
| `OrderPriceTimeAssignedMessage` | `messages.application` | `'R'` | 48 |
| `OrderPriceTimeAssignedTermsMessage` | `messages.application` | `'o'` | 48 |
| `StockStatusMessage` | `messages.application` | `'I'` | 59 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 41 |
| `TradeCancelledMessage` | `messages.application` | `'T'` | 21 |
| `TradeCancelledTermsMessage` | `messages.application` | `'q'` | 21 |
| `TradeCorrectionMessage` | `messages.application` | `'U'` | 48 |
| `TradeCorrectionTermsMessage` | `messages.application` | `'r'` | 53 |
| `TradeReportMessage` | `messages.application` | `'S'` | 67 |
| `TradeReportTermsMessage` | `messages.application` | `'p'` | 72 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Assign Cop Orders Message: 'Cop Order' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Assign Limit Message: 'Cop Limit' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Heartbeat Body: 'Admin Body' is counted by a field that is not a number of its own message

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-tsx-quantumfeedlevel2-xmt-v2-10:build
```


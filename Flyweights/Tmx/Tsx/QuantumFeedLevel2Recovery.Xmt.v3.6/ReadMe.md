# TMX Group Quantum Feed Level 2 Recovery Xmt v3.6

Generated Java Flyweights parser for Tmx Quantum Feed Level 2 Recovery Xmt v3.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Toronto Stock Exchange](..).

## Usage

Gradle project `:flyweights-tmx-tsx-quantumfeedlevel2recovery-xmt-v3-6` builds package `omi.flyweights.tmx.tsx.quantumfeedlevel2recovery.xmt.v3_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AssignCopNoOrdersMessage` | `messages.application` | `'B'` | 28 |
| `LoginRequest` | `messages.session` | `'1'` | 12 |
| `LoginResponse` | `messages.session` | `'2'` | 13 |
| `Logout` | `messages.session` | `'3'` | 4 |
| `MarketStateUpdateMessage` | `messages.application` | `'E'` | 10 |
| `MocImbalanceMessage` | `messages.application` | `'F'` | 62 |
| `OrderBookMessage` | `messages.application` | `'G'` | 43 |
| `OrderBookTermsMessage` | `messages.application` | `'j'` | 49 |
| `OrderBookedMessage` | `messages.application` | `'P'` | 51 |
| `OrderBookedTermsMessage` | `messages.application` | `'m'` | 57 |
| `OrderCancelledMessage` | `messages.application` | `'Q'` | 31 |
| `OrderCancelledTermsMessage` | `messages.application` | `'n'` | 31 |
| `OrderPriceTimeAssignedMessage` | `messages.application` | `'R'` | 51 |
| `OrderPriceTimeAssignedTermsMessage` | `messages.application` | `'o'` | 51 |
| `StockStatusMessage` | `messages.application` | `'I'` | 64 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 66 |
| `TradeCancelledMessage` | `messages.application` | `'T'` | 30 |
| `TradeCancelledTermsMessage` | `messages.application` | `'q'` | 24 |
| `TradeCorrectionMessage` | `messages.application` | `'U'` | 60 |
| `TradeCorrectionTermsMessage` | `messages.application` | `'r'` | 56 |
| `TradeReportMessage` | `messages.application` | `'S'` | 79 |
| `TradeReportTermsMessage` | `messages.application` | `'p'` | 75 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Ack: its layout is not one the Classes target can lay out either
- Assign Cop Orders Message: 'Cop Order' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Assign Limit Message: 'Cop Limit' repeats in a shape Flyweights does not read yet; it reads a list an earlier field counts
- Heartbeat Body: 'Admin Body' is counted by a field that is not an integer of its own message
- Reject: 'Rejected Business Header' is counted by a field that is not an integer of its own message
- Replay Request: 'Replay Range' is counted by a field that is not an integer of its own message
- Sequence Jump: 'Sequence Jump Record' is counted by a field that is not an integer of its own message

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-tsx-quantumfeedlevel2recovery-xmt-v3-6:build
```


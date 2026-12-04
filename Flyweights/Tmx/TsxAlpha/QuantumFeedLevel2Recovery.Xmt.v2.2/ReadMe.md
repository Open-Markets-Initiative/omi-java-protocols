# TMX Group Quantum Feed Level 2 Recovery Xmt v2.2

Generated Java Flyweights parser for Tmx Quantum Feed Level 2 Recovery Xmt v2.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [TSX Alpha Exchange](..).

## Usage

Gradle project `:flyweights-tmx-tsxalpha-quantumfeedlevel2recovery-xmt-v2-2` builds package `omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginRequest` | `messages.session` | `'1'` | 12 |
| `LoginResponse` | `messages.session` | `'2'` | 13 |
| `Logout` | `messages.session` | `'3'` | 4 |
| `MarketStateUpdateMessage` | `messages.application` | `'E'` | 10 |
| `OrderBookMessage` | `messages.application` | `'G'` | 43 |
| `OrderBookedMessage` | `messages.application` | `'P'` | 51 |
| `OrderCancelledMessage` | `messages.application` | `'Q'` | 31 |
| `OrderPriceTimeAssignedMessage` | `messages.application` | `'R'` | 51 |
| `StockStatusMessage` | `messages.application` | `'I'` | 62 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 53 |
| `TradeCancelledMessage` | `messages.application` | `'T'` | 24 |
| `TradeCancelledTermsMessage` | `messages.application` | `'q'` | 24 |
| `TradeCorrectionMessage` | `messages.application` | `'U'` | 52 |
| `TradeCorrectionTermsMessage` | `messages.application` | `'r'` | 55 |
| `TradeReportMessage` | `messages.application` | `'S'` | 71 |
| `TradeReportTermsMessage` | `messages.application` | `'p'` | 74 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Ack: its layout is not one the Classes target can lay out either
- Heartbeat Body: 'Admin Body' is counted by a field that is not an integer of its own message
- Reject: 'Rejected Business Header' is counted by a field that is not an integer of its own message
- Replay Request: 'Replay Range' is counted by a field that is not an integer of its own message
- Sequence Jump: 'Sequence Jump Record' is counted by a field that is not an integer of its own message

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-tsxalpha-quantumfeedlevel2recovery-xmt-v2-2:build
```


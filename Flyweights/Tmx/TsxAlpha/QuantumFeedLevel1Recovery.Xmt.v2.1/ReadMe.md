# TMX Group Quantum Feed Level 1 Recovery Xmt v2.1

Generated Java Flyweights parser for Tmx Quantum Feed Level 1 Recovery Xmt v2.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [TSX Alpha Exchange](..).

## Usage

Gradle project `:flyweights-tmx-tsxalpha-quantumfeedlevel1recovery-xmt-v2-1` builds package `omi.flyweights.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `EquityQuoteMessage` | `messages.application` | `'w'` | 36 |
| `LoginRequest` | `messages.session` | `'1'` | 12 |
| `LoginResponse` | `messages.session` | `'2'` | 13 |
| `Logout` | `messages.session` | `'3'` | 4 |
| `StockStatusMessage` | `messages.application` | `'v'` | 66 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 53 |
| `TradeCancelledMessage` | `messages.application` | `'t'` | 44 |
| `TradeMessage` | `messages.application` | `'s'` | 49 |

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
gradle :flyweights-tmx-tsxalpha-quantumfeedlevel1recovery-xmt-v2-1:build
```


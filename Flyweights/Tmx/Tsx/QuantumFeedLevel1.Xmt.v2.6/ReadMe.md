# TMX Group Quantum Feed Level 1 Xmt v2.6

Generated Java Flyweights parser for Tmx Quantum Feed Level 1 Xmt v2.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Toronto Stock Exchange](..).

## Usage

Gradle project `:flyweights-tmx-tsx-quantumfeedlevel1-xmt-v2-6` builds package `omi.flyweights.tmx.tsx.quantumfeedlevel1.xmt.v2_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `MocImbalanceMessage` | `messages.application` | `'u'` | 62 |
| `QuoteMessage` | `messages.application` | `'w'` | 36 |
| `StockStatusMessage` | `messages.application` | `'v'` | 84 |
| `SymbolStatusMessage` | `messages.application` | `'J'` | 66 |
| `TradeCancelledMessage` | `messages.application` | `'t'` | 50 |
| `TradeReportMessage` | `messages.application` | `'s'` | 57 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Heartbeat Body: 'Admin Body' is counted by a field that is not an integer of its own message

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-tsx-quantumfeedlevel1-xmt-v2-6:build
```


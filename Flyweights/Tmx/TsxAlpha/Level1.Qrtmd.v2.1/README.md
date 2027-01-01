# TMX Group Level 1 Qrtmd v2.1

Generated Java Flyweights parser for Tmx Level 1 Qrtmd v2.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [TSX Alpha Exchange](..).

## Usage

Gradle project `:flyweights-tmx-tsxalpha-level1-qrtmd-v2-1` builds package `omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `GeneralMessage` | `messages.application` |  | 104 |
| `MarketStateMessage` | `messages.application` |  | 26 |
| `QuoteMessage` | `messages.application` |  | 71 |
| `StockStateMessage` | `messages.application` |  | 83 |
| `SymbolStatusMessage` | `messages.application` |  | 136 |
| `TradeCancellationMessage` | `messages.application` |  | 87 |
| `TradeCorrectionMessage` | `messages.application` |  | 101 |
| `TradeMessage` | `messages.application` |  | 92 |
| `TradingTierStatusMessage` | `messages.application` |  | 40 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-tsxalpha-level1-qrtmd-v2-1:build
```


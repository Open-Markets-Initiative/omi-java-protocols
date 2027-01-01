# TMX Group Level 1 Qrtmd v2.8

Generated Java Flyweights parser for Tmx Level 1 Qrtmd v2.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Toronto Stock Exchange](..).

## Usage

Gradle project `:flyweights-tmx-tsx-level1-qrtmd-v2-8` builds package `omi.flyweights.tmx.tsx.level1.qrtmd.v2_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `CalculatedOpeningPriceMessage` | `messages.application` |  | 59 |
| `GeneralMessage` | `messages.application` |  | 104 |
| `IndicativePriceMessage` | `messages.application` |  | 44 |
| `MarketStateMessage` | `messages.application` |  | 26 |
| `MocImbalanceNotificationMessage` | `messages.application` |  | 102 |
| `MocPriceMovementDelayMessage` | `messages.application` |  | 59 |
| `QuoteMessage` | `messages.application` |  | 71 |
| `StockStateMessage` | `messages.application` |  | 85 |
| `SymbolStatusMessage` | `messages.application` |  | 164 |
| `TradeCancellationMessage` | `messages.application` |  | 97 |
| `TradeCorrectionMessage` | `messages.application` |  | 114 |
| `TradeMessage` | `messages.application` |  | 105 |
| `TradingTierStatusMessage` | `messages.application` |  | 40 |
| `TsxTsxvClosingPriceMessage` | `messages.application` |  | 61 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-tmx-tsx-level1-qrtmd-v2-8:build
```


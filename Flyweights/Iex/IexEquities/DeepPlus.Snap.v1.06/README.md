# Investors Exchange DeepPlus Snap v1.06

Generated Java Flyweights parser for Iex DeepPlus Snap v1.06.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [IEX Equities](..).

## Usage

Gradle project `:flyweights-iex-iexequities-deepplus-snap-v1-06` builds package `omi.flyweights.iex.iexequities.deepplus.snap.v1_06`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMessage` | `messages.application` | `'a'` | 37 |
| `ClearBookMessage` | `messages.application` | `'C'` | 17 |
| `ErrorResponseMessage` | `messages.application` | `'e'` | 1 |
| `OperationalHaltStatusMessage` | `messages.application` | `'O'` | 17 |
| `OrderDeleteMessage` | `messages.application` | `'R'` | 25 |
| `OrderExecutedMessage` | `messages.application` | `'L'` | 45 |
| `OrderModifyMessage` | `messages.application` | `'M'` | 37 |
| `RetailLiquidityIndicatorMessage` | `messages.application` | `'I'` | 17 |
| `SecurityDirectoryMessage` | `messages.application` | `'D'` | 30 |
| `SecurityEventMessage` | `messages.application` | `'E'` | 17 |
| `ShortSalePriceTestStatusMessage` | `messages.application` | `'P'` | 18 |
| `SnapshotEndMessage` | `messages.application` | `'x'` | 8 |
| `SnapshotRequestMessage` | `messages.application` | `'r'` | 56 |
| `SnapshotStartMessage` | `messages.application` | `'s'` | 8 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |
| `TradeBreakMessage` | `messages.application` | `'B'` | 37 |
| `TradeMessage` | `messages.application` | `'T'` | 37 |
| `TradingStatusMessage` | `messages.application` | `'H'` | 21 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Snapshot Data Message: 'Iex Tp Message Data' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-iex-iexequities-deepplus-snap-v1-06:build
```


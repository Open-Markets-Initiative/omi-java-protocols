# Investors Exchange Deep Snap v1.6

Generated Java Flyweights parser for Iex Deep Snap v1.6.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [IEX Equities](..).

## Usage

Gradle project `:flyweights-iex-iexequities-deep-snap-v1-6` builds package `omi.flyweights.iex.iexequities.deep.snap.v1_6`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionInformationMessage` | `messages.application` | `'A'` | 79 |
| `ErrorResponseMessage` | `messages.application` | `'e'` | 1 |
| `OfficialPriceMessage` | `messages.application` | `'X'` | 25 |
| `OperationalHaltStatusMessage` | `messages.application` | `'O'` | 17 |
| `PriceLevelBuyUpdateMessage` | `messages.application` | `'8'` | 29 |
| `PriceLevelSellUpdateMessage` | `messages.application` | `'5'` | 29 |
| `RetailLiquidityIndicatorMessage` | `messages.application` | `'I'` | 17 |
| `SecurityDirectoryMessage` | `messages.application` | `'D'` | 30 |
| `SecurityEventMessage` | `messages.application` | `'E'` | 17 |
| `ShortSalePriceTestStatusMessage` | `messages.application` | `'P'` | 18 |
| `SnapshotEndMessage` | `messages.application` | `'x'` | 8 |
| `SnapshotRequestMessage` | `messages.application` | `'r'` | 56 |
| `SnapshotStartMessage` | `messages.application` | `'s'` | 8 |
| `SystemEventMessage` | `messages.application` | `'S'` | 9 |
| `TradeBreakMessage` | `messages.application` | `'B'` | 37 |
| `TradeReportMessage` | `messages.application` | `'T'` | 37 |
| `TradingStatusMessage` | `messages.application` | `'H'` | 21 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Snapshot Data Message: 'Iex Tp Message Data' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-iex-iexequities-deep-snap-v1-6:build
```


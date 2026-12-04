# Brasil, Bolsa, Balcão Binary Unified Market Data Feed Sbe v1.8

Generated Java Flyweights parser for B3 Binary Unified Market Data Feed Sbe v1.8.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [B3 Derivatives](..).

## Usage

Gradle project `:flyweights-b3-b3derivatives-binaryumdf-sbe-v1-8` builds package `omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_8`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AuctionImbalance19Message` | `messages.application` |  | 32 |
| `ChannelReset11Message` | `messages.application` |  | 12 |
| `ClosingPrice17Message` | `messages.application` |  | 36 |
| `DeleteOrderMbO51Message` | `messages.application` |  | 44 |
| `EmptyBookMessage` | `messages.application` |  | 20 |
| `ExecutionStatistics56Message` | `messages.application` |  | 52 |
| `ExecutionSummary55Message` | `messages.application` |  | 64 |
| `ForwardTrade54Message` | `messages.application` |  | 68 |
| `HighPrice24Message` | `messages.application` |  | 32 |
| `LastTradePrice27Message` | `messages.application` |  | 68 |
| `LowPrice25Message` | `messages.application` |  | 32 |
| `MassDeleteOrdersMbO52Message` | `messages.application` |  | 28 |
| `OpenInterest29Message` | `messages.application` |  | 32 |
| `OpeningPrice15Message` | `messages.application` |  | 44 |
| `OrderMbO50Message` | `messages.application` |  | 64 |
| `PriceBand20Message` | `messages.application` |  | 48 |
| `PriceBand22Message` | `messages.application` |  | 48 |
| `QuantityBand21Message` | `messages.application` |  | 40 |
| `SecurityGroupPhase10Message` | `messages.application` |  | 32 |
| `SecurityStatus3Message` | `messages.application` |  | 36 |
| `SequenceMessage` | `messages.application` |  | 4 |
| `SettlementPrice28Message` | `messages.application` |  | 36 |
| `SnapshotFullRefreshHeader30Message` | `messages.application` |  | 32 |
| `TheoreticalOpeningPrice16Message` | `messages.application` |  | 40 |
| `Trade53Message` | `messages.application` |  | 56 |
| `TradeBust57Message` | `messages.application` |  | 48 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Deprecated Security Definition Message: 'Deprecated Underlyings Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- News 5 Message: 'Headline' is not a field of fixed width and position, which is all Flyweights reads yet
- Security Definition Message: 'Underlyings Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Snapshot Full Refresh Orders Mb O 71 Message: 'Snapshot Full Refresh Orders Mb O 71 Message No M D Entries Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-b3-b3derivatives-binaryumdf-sbe-v1-8:build
```


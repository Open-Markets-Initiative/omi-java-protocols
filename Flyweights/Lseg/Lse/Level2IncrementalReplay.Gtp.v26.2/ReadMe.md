# London Stock Exchange Level 2 Incremental Replay Gtp v26.2

Generated Java Flyweights parser for Lseg Level 2 Incremental Replay Gtp v26.2.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [London Stock Exchange](..).

## Usage

Gradle project `:flyweights-lseg-lse-level2incrementalreplay-gtp-v26-2` builds package `omi.flyweights.lseg.lse.level2incrementalreplay.gtp.v26_2`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderIncrementalMessage` | `messages.application` |  | 74 |
| `InstrumentDirectoryMessage` | `messages.application` |  | 138 |
| `LoginRequestMessage` | `messages.application` |  | 8 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `OrderBookClearMessage` | `messages.application` |  | 19 |
| `OrderDeleteMessage` | `messages.application` |  | 52 |
| `OrderModifyMessage` | `messages.application` |  | 77 |
| `ReplayAndRecoveryCompleteMessage` | `messages.application` |  | 5 |
| `ReplayRequestMessage` | `messages.application` |  | 12 |
| `ReplayResponseMessage` | `messages.application` |  | 13 |
| `StatisticsMessage` | `messages.application` |  | 74 |
| `StatisticsUpdateMessage` | `messages.application` |  | 47 |
| `SystemEventMessage` | `messages.application` |  | 11 |
| `TradeMessage` | `messages.application` |  | 63 |
| `TradeSummaryMessage` | `messages.application` |  | 91 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Instrument Status Message: 'New End Time' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-lse-level2incrementalreplay-gtp-v26-2:build
```


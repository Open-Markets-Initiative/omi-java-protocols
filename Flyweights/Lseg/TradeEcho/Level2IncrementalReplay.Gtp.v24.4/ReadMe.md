# London Stock Exchange Level 2 Incremental Replay Gtp v24.4

Generated Java Flyweights parser for Lseg Level 2 Incremental Replay Gtp v24.4.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [TRADEcho](..).

## Usage

Gradle project `:flyweights-lseg-tradeecho-level2incrementalreplay-gtp-v24-4` builds package `omi.flyweights.lseg.tradeecho.level2incrementalreplay.gtp.v24_4`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `InstrumentDirectoryMessage` | `messages.application` |  | 138 |
| `LoginRequestMessage` | `messages.application` |  | 8 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `OrderBookClearMessage` | `messages.application` |  | 19 |
| `OrderDeleteMessage` | `messages.application` |  | 52 |
| `ReplayAndRecoveryCompleteMessage` | `messages.application` |  | 5 |
| `ReplayRequestMessage` | `messages.application` |  | 12 |
| `ReplayResponseMessage` | `messages.application` |  | 13 |
| `SystemEventMessage` | `messages.application` |  | 11 |
| `SystematicInternaliserQuotesMessage` | `messages.application` |  | 81 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Instrument Status Message: 'New End Time' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-tradeecho-level2incrementalreplay-gtp-v24-4:build
```


# London Stock Exchange MiFID II Post Trade Replay Gtp v28.2.1

Generated Java Flyweights parser for Lseg MiFID II Post Trade Replay Gtp v28.2.1.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [TRADEcho](..).

## Usage

Gradle project `:flyweights-lseg-tradeecho-mifid2posttradereplay-gtp-v28-2-1` builds package `omi.flyweights.lseg.tradeecho.mifid2posttradereplay.gtp.v28_2_1`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `InstrumentDirectoryMessage` | `messages.application` |  | 138 |
| `InstrumentStatusMessage` | `messages.application` |  | 27 |
| `LoginRequestMessage` | `messages.session` |  | 8 |
| `LoginResponseMessage` | `messages.session` |  | 1 |
| `MifidIiTradeReportMessage` | `messages.application` |  | 560 |
| `ReplayAndRecoveryCompleteMessage` | `messages.session` |  | 5 |
| `ReplayRequestMessage` | `messages.session` |  | 12 |
| `ReplayResponseMessage` | `messages.session` |  | 13 |
| `StatisticsMessage` | `messages.application` |  | 74 |
| `SystemEventMessage` | `messages.application` |  | 11 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-tradeecho-mifid2posttradereplay-gtp-v28-2-1:build
```


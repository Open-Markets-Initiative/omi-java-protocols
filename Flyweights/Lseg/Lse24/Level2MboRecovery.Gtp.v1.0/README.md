# London Stock Exchange Level 2 MBO Recovery Gtp v1.0

Generated Java Flyweights parser for Lseg Level 2 MBO Recovery Gtp v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [London Stock Exchange 24](..).

## Usage

Gradle project `:flyweights-lseg-lse24-level2mborecovery-gtp-v1-0` builds package `omi.flyweights.lseg.lse24.level2mborecovery.gtp.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `AddOrderMboMessage` | `messages.application` |  | 64 |
| `AddOrderShortMboMessage` | `messages.application` |  | 43 |
| `InstrumentDirectoryExtendedMessage` | `messages.application` |  | 310 |
| `InstrumentStatusMessage` | `messages.application` |  | 27 |
| `LoginRequestMessage` | `messages.session` |  | 8 |
| `LoginResponseMessage` | `messages.session` |  | 1 |
| `OrderBookClearMessage` | `messages.application` |  | 19 |
| `RecoveryRequestMessage` | `messages.session` |  | 27 |
| `RecoveryResponseMessage` | `messages.session` |  | 13 |
| `ReplayAndRecoveryCompleteMessage` | `messages.session` |  | 5 |
| `StatisticsSnapshotMessage` | `messages.application` |  | 270 |
| `SystemEventMessage` | `messages.application` |  | 11 |
| `TradeMessage` | `messages.application` |  | 63 |

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-lse24-level2mborecovery-gtp-v1-0:build
```


# London Stock Exchange Level 1 Recovery Gtp v1.0

Generated Java Flyweights parser for Lseg Level 1 Recovery Gtp v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [London Stock Exchange 24](..).

## Usage

Gradle project `:flyweights-lseg-lse24-level1recovery-gtp-v1-0` builds package `omi.flyweights.lseg.lse24.level1recovery.gtp.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `LoginRequestMessage` | `messages.application` |  | 8 |
| `LoginResponseMessage` | `messages.application` |  | 1 |
| `OrderBookClearMessage` | `messages.application` |  | 19 |
| `RecoveryRequestMessage` | `messages.application` |  | 27 |
| `RecoveryResponseMessage` | `messages.application` |  | 13 |
| `ReplayAndRecoveryCompleteMessage` | `messages.application` |  | 5 |
| `StatisticsSnapshotMessage` | `messages.application` |  | 270 |
| `SystemEventMessage` | `messages.application` |  | 11 |
| `TopOfBookMessage` | `messages.application` |  | 84 |
| `TradeMessage` | `messages.application` |  | 63 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Instrument Directory Extended Message: 'Expiration Date' is a TextClock field, which Flyweights does not read yet
- Instrument Status Message: 'New End Time' is a TextClock field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-lseg-lse24-level1recovery-gtp-v1-0:build
```


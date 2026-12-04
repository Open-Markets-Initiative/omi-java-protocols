# OKX Market Data Sbe v1.0

Generated Java Flyweights parser for Okx Market Data Sbe v1.0.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [OKX Digital](..).

## Usage

Gradle project `:flyweights-okx-okxdigital-marketdata-sbe-v1-0` builds package `omi.flyweights.okx.okxdigital.marketdata.sbe.v1_0`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `BboTbtChannelEventMessage` | `messages.application` |  | 74 |
| `BooksL2TbtElpExponentUpdateEventMessage` | `messages.application` |  | 42 |
| `BooksL2TbtExponentUpdateEventMessage` | `messages.application` |  | 42 |
| `TradesChannelEventMessage` | `messages.application` |  | 62 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Books L 2 Tbt Channel Event Message: 'Books L 2 Tbt Channel Event Message Asks Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Books L 2 Tbt Elp Channel Event Message: 'Books L 2 Tbt Elp Channel Event Message Asks Groups' is not a field of fixed width and position, which is all Flyweights reads yet
- Snapshot Depth Response Event Message: 'Snapshot Depth Response Event Message Asks Groups' is not a field of fixed width and position, which is all Flyweights reads yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-okx-okxdigital-marketdata-sbe-v1-0:build
```


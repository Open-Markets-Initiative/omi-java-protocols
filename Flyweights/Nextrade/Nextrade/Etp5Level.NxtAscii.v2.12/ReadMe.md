# Nextrade Nextrade Etp Market Data 5 Level NxtAscii v2.12

Generated Java Flyweights parser for Nextrade Nextrade Etp Market Data 5 Level NxtAscii v2.12.

Messages are flyweights read where their bytes lie: decoding copies nothing and allocates nothing.

A protocol of [Nextrade](..).

## Usage

Gradle project `:flyweights-nextrade-nextrade-etp5level-nxtascii-v2-12` builds package `omi.flyweights.nextrade.nextrade.etp5level.nxtascii.v2_12`. Each message is a flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there, so decoding copies nothing and allocates nothing. A flyweight is valid only while those bytes are unchanged.

## Messages

Each flyweight carries its wire length as `BYTE_LENGTH` and the offset of each field as `<FIELD>_OFFSET`.

| Message | Package | Type | Bytes |
| --- | --- | --- | ---: |
| `PollingDataMessage` | `messages.application` |  | 5 |

## Not Yet Read

These messages have no flyweight yet; a decoder steps over them:

- Closing Price Trading Quote Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Issue Closing Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Market Operation Ts Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Market Operation Ts Plus Quote Mm Lp Quotes Included 5 Level Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Securities Order Filled Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Securities Order Filled Plus Quote Mm Lp Quotes Included 5 Level Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Securities Quote Mm Lp Quotes Included 5 Level Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet
- Triggering Removing Vi Message: 'Message Sequence Number' is a TextInteger field, which Flyweights does not read yet

## Build

Requires JDK 17 and Gradle, which fetches Agrona from Maven Central. Run from the repository root, since every protocol is a subproject of one build:

```
gradle :flyweights-nextrade-nextrade-etp5level-nxtascii-v2-12:build
```

